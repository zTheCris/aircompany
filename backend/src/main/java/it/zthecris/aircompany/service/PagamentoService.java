package it.zthecris.aircompany.service;

import it.zthecris.aircompany.dto.request.PagamentoRequest;
import it.zthecris.aircompany.dto.response.PagamentoResponse;
import it.zthecris.aircompany.entity.Pagamento;
import it.zthecris.aircompany.entity.Prenotazione;
import it.zthecris.aircompany.entity.StatoPagamento;
import it.zthecris.aircompany.exception.PagamentoNotFoundException;
import it.zthecris.aircompany.exception.PrenotazioneNotFoundException;
import it.zthecris.aircompany.exception.StatoPagamentoNotFoundException;
import it.zthecris.aircompany.repository.PagamentoRepository;
import it.zthecris.aircompany.repository.PrenotazioneRepository;
import it.zthecris.aircompany.repository.StatoPagamentoRepository;
import it.zthecris.aircompany.utility.PagamentoMapper;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
public class PagamentoService {
    private final PrenotazioneRepository prenotazioneRepository;
    private final PagamentoRepository pagamentoRepository;
    private final PagamentoMapper pagamentoMapper;
    private final StatoPagamentoRepository statoPagamentoRepository;

    public PagamentoService(PrenotazioneRepository prenotazioneRepository, PagamentoRepository pagamentoRepository, PagamentoMapper pagamentoMapper,StatoPagamentoRepository statoPagamentoRepository) {
        this.prenotazioneRepository = prenotazioneRepository;
        this.pagamentoRepository = pagamentoRepository;
        this.pagamentoMapper = pagamentoMapper;
        this.statoPagamentoRepository = statoPagamentoRepository;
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
     * Il metodo simula l'aggiunta di un pagamento, attraverso un provider esterno, che restituisce un codice di transazione.
     *
     * @param idPrenotazione   l'id della prenotazione effettuata.
     */
    @Transactional
    public PagamentoResponse addPagamento(Integer idPrenotazione, PagamentoRequest pagamentoRequest) {
        // Prima di tutto, mi ricavo la prenotazione che è stata effettuata.
        Prenotazione prenotazione = prenotazioneRepository.findById(idPrenotazione)
                .orElseThrow(() -> new PrenotazioneNotFoundException("Prenotazione non trovata."));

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

        pagamento.setStatoPagamento(statoPagamento);
        pagamento.setMetodo(pagamentoRequest.getMetodo());
        // Hibernate collegherà la prenotazione al pagamento.
        prenotazione.getPagamenti().add(pagamento);
        // Dal lato del pagamento però, la FK la devo impostare io!.
        pagamento.setPrenotazione(prenotazione);
        return pagamentoMapper.toPagamentoResponse(pagamentoRepository.save(pagamento));
    }
}

