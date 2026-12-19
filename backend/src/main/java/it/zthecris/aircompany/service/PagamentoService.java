package it.zthecris.aircompany.service;

import it.zthecris.aircompany.dto.request.PagamentoRequest;
import it.zthecris.aircompany.dto.response.PagamentoResponse;
import it.zthecris.aircompany.entity.Pagamento;
import it.zthecris.aircompany.entity.Prenotazione;
import it.zthecris.aircompany.entity.StatoPagamento;
import it.zthecris.aircompany.entity.StatoPrenotazione;
import it.zthecris.aircompany.exception.PagamentoNotFoundException;
import it.zthecris.aircompany.exception.PrenotazioneNotFoundException;
import it.zthecris.aircompany.exception.StatoPagamentoNotFoundException;
import it.zthecris.aircompany.exception.StatoPrenotazioneNotFoundException;
import it.zthecris.aircompany.repository.PagamentoRepository;
import it.zthecris.aircompany.repository.PrenotazioneRepository;
import it.zthecris.aircompany.repository.StatoPagamentoRepository;
import it.zthecris.aircompany.repository.StatoPrenotazioneRepository;
import it.zthecris.aircompany.utility.PagamentoMapper;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class PagamentoService {
    private final PrenotazioneRepository prenotazioneRepository;
    private final PagamentoRepository pagamentoRepository;
    private final PagamentoMapper pagamentoMapper;
    private final StatoPagamentoRepository statoPagamentoRepository;
    private final StatoPrenotazioneRepository statoPrenotazioneRepository;

    public PagamentoService(PrenotazioneRepository prenotazioneRepository, PagamentoRepository pagamentoRepository, PagamentoMapper pagamentoMapper, StatoPagamentoRepository statoPagamentoRepository, StatoPrenotazioneRepository statoPrenotazioneRepository) {
        this.prenotazioneRepository = prenotazioneRepository;
        this.pagamentoRepository = pagamentoRepository;
        this.pagamentoMapper = pagamentoMapper;
        this.statoPagamentoRepository = statoPagamentoRepository;
        this.statoPrenotazioneRepository = statoPrenotazioneRepository;
    }
    public List<PagamentoResponse> getAll() {
        return pagamentoRepository.findAll().stream().map(pagamentoMapper::toPagamentoResponse).toList();
    }
    /**
     * Metodo per ottenere i pagamenti associati ad una prenotazione.
     * Una prenotazione può avere più pagamenti associati, ad esempio in caso di tentativi di pagamento falliti.
     *
     * @param idPrenotazione l'id della prenotazione di cui si vogliono ottenere i pagamenti.
     * @return una lista di PagamentoResponse, che rappresentano i pagamenti associati alla prenotazione.
     * @throws PrenotazioneNotFoundException se la prenotazione con l'id specificato non esiste.
     * @throws PagamentoNotFoundException    se non ci sono pagamenti associati alla prenotazione.
     */
    public List<PagamentoResponse> getPagamentiByPrenotazione(Integer idPrenotazione) {
        Prenotazione prenotazione = prenotazioneRepository.findById(idPrenotazione)
                .orElseThrow(() -> new PrenotazioneNotFoundException("Prenotazione non trovata."));
        // Poichè ci possono essere piu' pagamenti/tentativi di pagamento, il database può rispondere con piu' di un dato.
        List<Pagamento> pagamenti = pagamentoRepository.findAllByPrenotazione(prenotazione);
        if (pagamenti.isEmpty())
            throw new PagamentoNotFoundException("Non ci sono pagamenti associati a questa prenotazione. Contattare assistenza.");
        return pagamenti.stream().map(pagamentoMapper::toPagamentoResponse).toList();
    }
    
    /**
     * Metodo per aggiungere un pagamento ad una prenotazione.
     *
     *
     * @param idPrenotazione   l'id della prenotazione effettuata.
     */
    @Transactional
    public PagamentoResponse addPagamento(Integer idPrenotazione, PagamentoRequest pagamentoRequest) {
        // Prima di tutto, mi ricavo la prenotazione che è stata effettuata.
        Prenotazione prenotazione = prenotazioneRepository.findById(idPrenotazione)
                .orElseThrow(() -> new PrenotazioneNotFoundException("Prenotazione non trovata."));
        // Devo controllare se è l'utente autenticato a fare il pagamento.
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String cf = authentication!=null ? authentication.getName() :  "";
        if(!prenotazione.getCliente().getCf().equalsIgnoreCase(cf))
            throw new AccessDeniedException("Non sei il proprietario di questa prenotazione.");

        // Controllo se la prenotazione è modificabile (in attesa)
        if (!prenotazione.getStatoPrenotazione().getNome().equalsIgnoreCase("IN_ATTESA"))
            throw new AccessDeniedException("Non è possibile modificare la prenotazione.");

        // Controllo se non esistono pagamenti attivi
        Set<Pagamento> pagamenti = prenotazione.getPagamenti();

        for (Pagamento p : pagamenti) {
            // Entro qui solo se c'è almeno un pagamento.
            // Devo controllare che non ci siano pagamenti IN_ATTESA,COMPLETATO,IN_VERIFICA,AUTORIZZATO.
            if (p.getStatoPagamento().getNome().equalsIgnoreCase("IN_ATTESA") ||
                    p.getStatoPagamento().getNome().equalsIgnoreCase("COMPLETATO") ||
                    p.getStatoPagamento().getNome().equalsIgnoreCase("IN_VERIFICA") ||
                    p.getStatoPagamento().getNome().equalsIgnoreCase("AUTORIZZATO")
            )
                throw new AccessDeniedException("Non è possibile tentare un nuovo pagamento. Lo stato del pagamento è:" + p.getStatoPagamento().getNome());
        }

        // Se sono qui, posso andare avanti. Ora devo recuperare importo e valuta della prenotazione per poterli salvare nella nuova entità.
        Pagamento pagamento = new Pagamento();

        // ATTENZIONE: LA DATA DI PAGAMENTO VIENE MESSA NEL MOMENTO IN CUI IL PROVIDER RISPONDERA' CORRETTAMENTE!
//        pagamento.setDataPagamento(LocalDateTime.now());

        // L'importo totale contiene l'informazione del prezzo con i passeggeri.
        pagamento.setImporto(prenotazione.getImportoTotale());
        pagamento.setValuta(prenotazione.getValuta());
        // Prendo dal DB lo stato IN ATTESA, per la creazione del record.
        StatoPagamento statoPagamento = statoPagamentoRepository.findByNome("IN_ATTESA")
                        .orElseThrow(() -> new StatoPagamentoNotFoundException("Errore: lo stato del volo di default non è stato trovato. Contattare amministratore."));
        // Tutti i set dei campi.
        pagamento.setStatoPagamento(statoPagamento);
        // CARTA DI CREDITO, BONIFICO, ecc.
        pagamento.setMetodo(pagamentoRequest.getMetodo());
        // Hibernate collegherà questo pagamento creato all aprenotazione.
        prenotazione.getPagamenti().add(pagamento);
        // Dal lato del pagamento però, la FK la devo impostare io!.
        pagamento.setPrenotazione(prenotazione);
        // Per il codiceTransazione e dataPagamento, sarà il metodo esitoPagamento (chiamato dal provider) a compilarne i campi.
        return pagamentoMapper.toPagamentoResponse(pagamentoRepository.save(pagamento));
    }

    // Esito del pagamento. In un caso reale, il provider esterno mi risponderebbe con un esito positivo o negativo. In questo caso, simulo l'esito del pagamento.

    /**
     * Il metodo viene chiamato da un eventuale provider che autenticherà l'avvenuto pagamento. Il provider deve sapere a quale pagamento fa riferimento,
     * quindi il metodo cambia lo stato della prenotazione in {@code PAGATA}, se l'esito del pagamento è {@code COMPLETATO}, e aggiunge un codice per la transazione e la sua data.
     * @param idPagamento l'id del pagamento su cui agire
     * @param esito l'esito della transazione
     * @return
     */
    @Transactional
    public PagamentoResponse esitoPagamento(Integer idPagamento, String esito) {
        // Ricavo il pagamento in base all'id
        Pagamento pagamento = pagamentoRepository.findById(idPagamento)
                .orElseThrow(() -> new PagamentoNotFoundException("Il pagamento con ID: " + idPagamento + " non è stato trovato."));

        // Ora controllo se il pagamento è in attesa o è scaduto, altrimenti non permetto la modifica
        if (!pagamento.getStatoPagamento().getNome().equalsIgnoreCase("IN_ATTESA") ||
                pagamento.getStatoPagamento().getNome().equalsIgnoreCase("SCADUTO"))
            throw new AccessDeniedException("Il pagamento non può essere modificato poichè è in uno stato non modificabile.");

        // Posso modificarne lo stato. Se lo stato non lo riconosco, lascio il pagamento in attesa.
        StatoPagamento statoPagamento = statoPagamentoRepository.findByNome(esito.toUpperCase())
                .orElseThrow(() -> new StatoPagamentoNotFoundException("Esito pagamento non trovato.")
                );

        // Devo generare il codice transazione. Utilizzo gli UUID per semplicità.
        String codiceTransazione = UUID.randomUUID().toString();
        StatoPrenotazione statoPrenotazione;
        // Se l'esito è positivo, posso settare lo stato della prenotazione a PAGATA.
        if (esito.equalsIgnoreCase("COMPLETATO")) {
            // Se il pagamento è completato, allora setto la data di oggi al pagamento.
            statoPrenotazione = statoPrenotazioneRepository.findByNome("PAGATA")
                    .orElseThrow(() -> new StatoPrenotazioneNotFoundException("Errore: non ho trovato lo stato PAGATA"));
            pagamento.setDataPagamento(LocalDateTime.now());
            pagamento.getPrenotazione().setStatoPrenotazione(statoPrenotazione);
        }
        // I set che valgono per qualsiasi caso.
        pagamento.setCodiceTransazione(codiceTransazione);
        pagamento.setStatoPagamento(statoPagamento);
        return pagamentoMapper.toPagamentoResponse(pagamentoRepository.save(pagamento));
    }
    @Transactional
    public PagamentoResponse annullaPagamento(Integer idPagamento){
        // Cerco se l'id esiste.
        Pagamento pagamento = pagamentoRepository.findById(idPagamento)
                .orElseThrow(()-> new PagamentoNotFoundException("Pagamento non trovato."));
        // Controllo se l'utente che ha pagato, collegato all'utente della prenotazione, è lo stesso
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String cf = authentication!=null ? authentication.getName() :  "";
        if(!pagamento.getPrenotazione().getCliente().getCf().equalsIgnoreCase(cf))
            throw new AccessDeniedException("Non sei il proprietario di questa prenotazione.");
        // Controllo se il pagamento è in uno stato annullabile.
        if(!pagamento.getStatoPagamento().getNome().equalsIgnoreCase("IN_ATTESA") ||
                pagamento.getStatoPagamento().getNome().equalsIgnoreCase("SCADUTO"))
            throw new AccessDeniedException("Non è possibile annullare questo pagamento.");

        StatoPagamento statoPagamento = statoPagamentoRepository.findByNome("ANNULLATO")
                .orElseThrow(() -> new StatoPagamentoNotFoundException("Errore interno: stato pagamento non trovato."));
        pagamento.setStatoPagamento(statoPagamento);
        return pagamentoMapper.toPagamentoResponse(pagamentoRepository.save(pagamento));
    }


    public PagamentoResponse getById(Integer id) {
        return pagamentoMapper.toPagamentoResponse(pagamentoRepository.findById(id).orElseThrow(()-> new PrenotazioneNotFoundException("Prenotazione con id" + id + " non trovata.")));
    }
}

