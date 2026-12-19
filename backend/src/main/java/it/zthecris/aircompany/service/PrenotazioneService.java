package it.zthecris.aircompany.service;

import it.zthecris.aircompany.dto.request.PasseggeroRequest;
import it.zthecris.aircompany.dto.request.PrenotazioneRequest;
import it.zthecris.aircompany.dto.response.PrenotazioneResponse;
import it.zthecris.aircompany.entity.*;
import it.zthecris.aircompany.exception.*;
import it.zthecris.aircompany.repository.*;
import it.zthecris.aircompany.utility.PasseggeroMapper;
import it.zthecris.aircompany.utility.PrenotazioneMapper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PrenotazioneService {
    // La prenotazione richiede l'utilizzo di:
    // passeggero, stato prenotazione, volo, prenotazione e cliente (per vedere chi ha prenotato).
    private final StatoPrenotazioneRepository statoPrenotazioneRepository;
    private final VoloRepository voloRepository;
    private final PrenotazioneRepository prenotazioneRepository;
    private final ClienteRepository clienteRepository;
    private final PasseggeroMapper passeggeroMapper;
    private final PrenotazioneMapper prenotazioneMapper;
    private final PasseggeroRepository passeggeroRepository;
    private final StatoPagamentoRepository statoPagamentoRepository;
    private final PagamentoRepository pagamentoRepository;

    public PrenotazioneService(StatoPrenotazioneRepository statoPrenotazioneRepository, VoloRepository voloRepository, PrenotazioneRepository prenotazioneRepository, ClienteRepository clienteRepository, PasseggeroMapper passeggeroMapper, PrenotazioneMapper prenotazioneMapper, PasseggeroRepository passeggeroRepository, StatoPagamentoRepository statoPagamentoRepository, PagamentoRepository pagamentoRepository) {
        this.statoPrenotazioneRepository = statoPrenotazioneRepository;
        this.voloRepository = voloRepository;
        this.prenotazioneRepository = prenotazioneRepository;
        this.clienteRepository = clienteRepository;
        this.passeggeroMapper = passeggeroMapper;
        this.prenotazioneMapper = prenotazioneMapper;
        this.passeggeroRepository = passeggeroRepository;
        this.statoPagamentoRepository = statoPagamentoRepository;
        this.pagamentoRepository = pagamentoRepository;
    }

    /*
      ==================================================================
                              GET
      ==================================================================
     */
    public List<PrenotazioneResponse> getAll() {
        return prenotazioneRepository.findAll().stream().map(prenotazioneMapper::toPrenotazioneResponse).toList();
    }

    public PrenotazioneResponse getById(Integer id) {
        Prenotazione prenotazione = prenotazioneRepository.findById(id)
                .orElseThrow(() -> new PrenotazioneNotFoundException("Prenotazione non trovata."));
        return prenotazioneMapper.toPrenotazioneResponse(prenotazione);
    }

    // Tutte le prenotazioni in cui c'è un passeggero
    public List<PrenotazioneResponse> getByCfPasseggero(String cf) {
        return prenotazioneRepository.findAllByPasseggeri_Cf(cf).stream().map(prenotazioneMapper::toPrenotazioneResponse).toList();
    }

    // Tutte le prenotazioni effettuate dal cliente registrato
    public List<PrenotazioneResponse> getByCliente() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        // Mi prendo il cf dell'autenticato.
        String cfAuth = authentication != null ? authentication.getName() : "";
        Cliente cliente = clienteRepository.findById(cfAuth)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente non trovato."));
        return prenotazioneRepository.findAllByCliente(cliente).stream().map(prenotazioneMapper::toPrenotazioneResponse).toList();
    }


     /*
      ==================================================================
                              POST
      ==================================================================
     */

    @Transactional
    public PrenotazioneResponse addPrenotazione(PrenotazioneRequest prenotazioneRequest) {
        // In questo modo, mi ricavo l'utente LOGGATO che sta effettuando la prenotazione.
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        // Estraggo lo username dall'autenticazione dell'utente che ha chiamato l'endpoint
        String cf = authentication != null ? authentication.getName() : "";

        Cliente cliente = clienteRepository.findById(cf)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente non trovato."));
        Prenotazione prenotazione = new Prenotazione();
        // Mi cerco il volo. Poichè possono esistere più voli con lo stesso codice (e.g. in 1 anno il volo AZ100 parte 200 volte), la ricerca va fatta per forza per id
        // (in alternativa, numero del volo, giorno e ora, cosi da avere un unico risultato.)
        Volo volo = voloRepository.findById(prenotazioneRequest.getIdVolo())
                .orElseThrow(() -> new VoloNotFoundException("Nessun volo trovato con ID: " + prenotazioneRequest.getIdVolo() + "."));
        // Prima di chiamare il mapper, sovrascrivo il Set di Passeggeri con l'oggetto Passeggero sincronizzato con il Database, se esiste non aggiungo.
        // Devo settare la data, il Cliente e lo Stato della Prenotazione.
        // La prenotazione di default, la metto in "IN_ATTESA".
        StatoPrenotazione statoPrenotazione = statoPrenotazioneRepository.findByNome("IN_ATTESA")
                .orElseThrow(() -> new RuntimeException("Errore: non sono riuscito a trovare lo stato default."));
        for (PasseggeroRequest p : prenotazioneRequest.getPasseggeri()) {
            // Per ogni passeggero, devo settare entrambe le relazioni bidirezionali. Quindi, dire alla prenotazione quali passeggeri ci sono e al passeggero a quale prenotazione è registrato.
            Passeggero pConvertito = passeggeroMapper.toPasseggero(p);
            // Aggiungo alla lista di Passeggeri della Prenotazione il Passeggero p. Sarà Hibernate a fare la PERSIST a cascata.
            prenotazione.getPasseggeri().add(pConvertito);
            // Dico al Passeggero in quale prenotazione sta, ovvero quella che sto creando.
            pConvertito.setPrenotazione(prenotazione);
        }
        // I set fatti a livello service su dati NON semplici.
        prenotazione.setCliente(cliente);
        prenotazione.setDataPrenotazione(LocalDateTime.now());
        prenotazione.setVolo(volo);
        prenotazione.setStatoPrenotazione(statoPrenotazione);
        // Devo congelare il prezzo del volo a quando l'utente ha prenotato cosi che se cambia rimane l'informazione salvata.
        prenotazione.setPrezzoPrenotato(volo.getPrezzoBase());
        // Per ora, la valuta rimane congelata in base a quella del volo. In futuro, questo verrà calcolato da una funzione convertitrice.
        prenotazione.setValuta(volo.getValuta());
        // Ora calcolo l'importo in base a quanti passeggeri ci sono, e il prezzo della prenotazione non cambia.
        prenotazione.setImportoTotale(calcolaImporto(prenotazione));
        return prenotazioneMapper.toPrenotazioneResponse(prenotazioneRepository.save(prenotazione));
    }

    /*
     ==================================================================
                             PUT
     ==================================================================
    */
    @Transactional
    public PrenotazioneResponse modificaPrenotazione(Integer id,PrenotazioneRequest prenotazioneRequest) {
        // Recupero la prenotazione tramite ID
        Prenotazione prenotazione = prenotazioneRepository.findById(id)
                .orElseThrow(() -> new PrenotazioneNotFoundException("Prenotazione non trovata."));
        // Adesso, verifico se il cliente che ha creato la prenotazione sia effettivametne lo stesso che la sta modificando.
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String cfAuth = authentication != null ? authentication.getName() : "";
        Cliente cliente = clienteRepository.findById(cfAuth)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente non trovato."));
        if (!cliente.getCf().equalsIgnoreCase(prenotazione.getCliente().getCf()))
            throw new AccessDeniedException("Non sei autorizzato a modificare questa prenotazione.");

        // Se la prenotazione non è in attesa, allora non è possibile modificarla. (e.s, il biglietto d'imbarco è stato già stampato o la prenotazione è stata annullata)
        // Per vedere se c'è un pagamento in uno stato non modificabile, uso gli Stream e vedo
        // se c'è un pagamento con stato in attesa, autorizzato o in verifica, lancio la stessa eccezione.
        // Lo faccio attraverso la anyMatch.
        if (!prenotazione.getStatoPrenotazione().getNome().equalsIgnoreCase("IN_ATTESA") ||
            prenotazione.getPagamenti().stream().anyMatch(pagamento ->
                pagamento.getStatoPagamento().getNome().equalsIgnoreCase("IN_ATTESA") ||
                pagamento.getStatoPagamento().getNome().equalsIgnoreCase("AUTORIZZATO") ||
                pagamento.getStatoPagamento().getNome().equalsIgnoreCase("IN_VERIFICA")
            )
        ) {
            // Se la prenotazione è in attesa o c'è un pagamento in sospeso, non è modificabile.
            throw new AccessDeniedException("La prenotazione non è modificabile.");
        }
        // Controllo se la richiesta ha un id volo diverso
        if(!prenotazione.getVolo().getId().equals(prenotazioneRequest.getIdVolo())){
            throw new IllegalArgumentException("Non è possibile modificare l'ID del Volo della prenotazione. Contattare assistenza.");
        }

        // Ora il controllo sui passeggeri.
        for (PasseggeroRequest p: prenotazioneRequest.getPasseggeri()){
            Passeggero passeggero = passeggeroRepository.findByCfAndPrenotazione(p.getCf(),prenotazione);
            if (passeggero!=null){
                // Il mapper aggiorna solo se i dati sono diversi, quindi non c'è bisogno di fare un controllo.
                passeggeroMapper.updatePasseggero(passeggero,p);
            }
            else{
                // Se il passeggero non esiste, lo creo e lo aggiungo alla prenotazione.
                Passeggero pConvertito = passeggeroMapper.toPasseggero(p);
                prenotazione.getPasseggeri().add(pConvertito);
                pConvertito.setPrenotazione(prenotazione);
            }
        }
        // Una volta fuori, so che tutti i passeggeri della richiesta sono stati aggiornati o aggiunti. Ora devo rimuovere quelli che non sono più presenti nella richiesta.
        Set<Passeggero> passeggeriRimossi = prenotazione.getPasseggeri()
                .stream()
                // Per ogni passeggero della prenotazione, apro uno stream parallelo sui passeggeri della richiesta.
                .filter(p -> prenotazioneRequest
                        .getPasseggeri()
                        .stream()
                        // Se il codice fiscale del passeggero E' uguale a quello della richiesta, allora non lo rimuovo. Altrimenti, si.
                        // La noneMatch mi serve per dire che se il passeggero della prenotazione non è presente nella richiesta, allora il passeggero va rimosso (da passaggeriRimossi).
                        .noneMatch(pr -> pr.getCf().equalsIgnoreCase(p.getCf())))
                .collect(Collectors.toSet());
        // Rimuovo i passeggeri rimossi dalla prenotazione. Quindi, imposto la Set dei passeggeri a un nuovo Set senza i passeggeri rimossi.
        // Utilizzo il metodo removeAll dei Set che rimuove tutti gli elementi presenti in passeggeriRimossi dalla Set dei passeggeri della prenotazione.
        prenotazione.getPasseggeri().removeAll(passeggeriRimossi);
        // Lo stato della prenotazione, verrà aggiornato in un altro metodo.
        passeggeroRepository.deleteAll(passeggeriRimossi);
        // Adesso però, devo anche aggiornare l'importo reale della prenotazione con i passeggeri in meno.
        prenotazione.setImportoTotale(calcolaImporto(prenotazione));
        // Ora che ho fatto tutto, salvo.
        return prenotazioneMapper.toPrenotazioneResponse(prenotazioneRepository.save(prenotazione));
        // Le altre informazioni, come il volo, la data di prenotazione e il cliente che ha effettuato la prenotazione, non possono essere modificate.
    }

    /*
     ==================================================================
                           DELETE
     ==================================================================
    */
    @Transactional
    public String deletePrenotazione(Integer id) {
        Prenotazione prenotazione = prenotazioneRepository.findById(id)
                .orElseThrow(() -> new PrenotazioneNotFoundException("Prenotazione non trovata."));
        // Invece che eliminare direttamente la prenotazione, la metto in stato "ANNULLATA". In questo modo, il cliente può vedere la prenotazione annullata e non perderla.
        StatoPrenotazione statoAnnullata = statoPrenotazioneRepository.findByNome("ANNULLATA")
                .orElseThrow(() -> new RuntimeException("Errore: non sono riuscito a trovare lo stato ANNULLATA."));
        prenotazione.setStatoPrenotazione(statoAnnullata);
        prenotazioneRepository.save(prenotazione);
        // In questo modo, se vogliamo vedere le prenotazioni annullate di un passeggero, possiamo farlo. Se invece vogliamo vedere solo le prenotazioni attive, possiamo filtrare per stato diverso da ANNULLATA.
        return "Prenotazione cancellata correttamente.";
    }
   /*
     ==================================================================
                           METODI PRIVATI
     ==================================================================
    */

    /**
     * L'importo della prenotazione cambia in base a quanti passeggeri sono prenotati.
     * @param prenotazione
     * @return
     */
    private BigDecimal calcolaImporto(Prenotazione prenotazione) {
        BigDecimal prezzoRet = prenotazione.getPrezzoPrenotato();
        prezzoRet = prezzoRet.multiply(BigDecimal.valueOf(prenotazione.getPasseggeri().size()));
        //
        return prezzoRet;
    }
    /**
     * Metodo per invalidare prenotazioni la quale lo stato è in attesa da X minuti.
     * Il tempo della scadenza è determinato da una costante,  aggiorna suddetta prenotazione da "IN_ATTESA" a "SCADUTA",
     * e tutti i pagamenti associati a quella prenotazione da "IN_ATTESA" a "SCADUTO".
     * Questo metodo viene chiamato da un task schedulato ogni minuto.
     *
     */
    @Transactional
    @Scheduled(fixedDelay = 60000) // Ogni minuto
    public void controllaPrenotazione(){
        // Costante per la durata in minuti.
        final int MINUTI_SCADENZA = 15;
        // Recupero le prenotazioni in attesa.
        List<Prenotazione> prenotazioni = prenotazioneRepository.findByStatoPrenotazione_Nome("IN_ATTESA");
        // La calcolo solo la prima volta.
        LocalDateTime dataScadenza = LocalDateTime.now().minusMinutes(MINUTI_SCADENZA);
        // Lo stesso per gli oggetti nel repository, li chiamo una volta sola poichè sono costanti.
        StatoPrenotazione statoPrenotazione = statoPrenotazioneRepository.findByNome("SCADUTA")
                .orElseThrow(() -> new StatoPrenotazioneNotFoundException("Errore interno: stato non trovato."));
        StatoPagamento statoPagamento = statoPagamentoRepository.findByNome("SCADUTO")
                .orElseThrow(() -> new StatoPagamentoNotFoundException("Errore interno: stato non trovato."));

        for (Prenotazione p: prenotazioni){
            // Se la data della prenotazione è oltre la data di adesso meno 15 minuti, vuol dire che sono passati.
            if(p.getDataPrenotazione().isBefore(dataScadenza) && p.getPagamenti().stream().noneMatch(pagamento ->
                    pagamento.getStatoPagamento().getNome().equalsIgnoreCase("COMPLETATO") ||
                    pagamento.getStatoPagamento().getNome().equalsIgnoreCase("AUTORIZZATO") ||
                    pagamento.getStatoPagamento().getNome().equalsIgnoreCase("IN_VERIFICA")
            )){
                // Se non ci sono pagamenti completati,autorizzati, o in verifica e se la prenotazione è stata creata 15 minuti fa, allora la posso annullare.
                p.setStatoPrenotazione(statoPrenotazione);
                // Sui pagamenti in attesa, poichè sono passati piu' di 15 minuti, devo farli scadere.
                p.getPagamenti().stream().filter(pagamento -> pagamento.getStatoPagamento().getNome().equalsIgnoreCase("IN_ATTESA")).forEach(pagamento -> pagamento.setStatoPagamento(statoPagamento));
            }
        }
    }
}
