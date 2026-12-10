package it.zthecris.aircompany.service;

import it.zthecris.aircompany.dto.request.PasseggeroRequest;
import it.zthecris.aircompany.dto.request.PrenotazioneRequest;
import it.zthecris.aircompany.dto.response.PrenotazioneResponse;
import it.zthecris.aircompany.entity.*;
import it.zthecris.aircompany.exception.ClienteNotFoundException;
import it.zthecris.aircompany.exception.VoloNotFoundException;
import it.zthecris.aircompany.repository.*;
import it.zthecris.aircompany.utility.PasseggeroMapper;
import it.zthecris.aircompany.utility.PrenotazioneMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class PrenotazioneService {
    // La prenotazione richiede l'utilizzo di:
    // passeggero, stato prenotazione, volo, prenotazione e cliente (per vedere chi ha prenotato).
    private final PasseggeroRepository passeggeroRepository;
    private final StatoPrenotazioneRepository statoPrenotazioneRepository;
    private final VoloRepository voloRepository;
    private final PrenotazioneRepository prenotazioneRepository;
    private final ClienteRepository clienteRepository;
    private final PasseggeroMapper passeggeroMapper;
    private final PrenotazioneMapper prenotazioneMapper;

    public PrenotazioneService(PasseggeroRepository passeggeroRepository, StatoPrenotazioneRepository statoPrenotazioneRepository, VoloRepository voloRepository, PrenotazioneRepository prenotazioneRepository, ClienteRepository clienteRepository, PasseggeroMapper passeggeroMapper, PrenotazioneMapper prenotazioneMapper) {
        this.passeggeroRepository = passeggeroRepository;
        this.statoPrenotazioneRepository = statoPrenotazioneRepository;
        this.voloRepository = voloRepository;
        this.prenotazioneRepository = prenotazioneRepository;
        this.clienteRepository = clienteRepository;
        this.passeggeroMapper = passeggeroMapper;
        this.prenotazioneMapper = prenotazioneMapper;
    }

    public List<PrenotazioneResponse> getAll(){
        return prenotazioneRepository.findAll().stream().map(prenotazioneMapper::toPrenotazioneResponse).toList();
    }

    @Transactional
    public PrenotazioneResponse addPrenotazione(PrenotazioneRequest prenotazioneRequest){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        // In questo modo, mi ricavo l'utente LOGGATO che sta effettuando la prenotazione.
        String cf = authentication != null ? authentication.getName() : "";
        Cliente cliente = clienteRepository.findById(cf)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente non trovato."));
        Prenotazione prenotazione = new Prenotazione();
        // Mi cerco il volo. Poichè possono esistere più voli con lo stesso codice (e.g. in 1 anno il volo AZ100 parte 200 volte), la ricerca va fatta per forza per id
        // (in alternativa, numero del volo, giorno e ora, cosi da avere un unico risultato.)
        Volo volo = voloRepository.findById(prenotazioneRequest.getIdVolo())
                .orElseThrow(() -> new VoloNotFoundException("Nessun volo trovato con ID: "+ prenotazioneRequest.getIdVolo() + "."));
        // Prima di chiamare il mapper, sovrascrivo il Set di Passeggeri con l'oggetto Passeggero sincronizzato con il Database, se esiste non aggiungo.
        Set<Passeggero> passeggeri = new HashSet<>();
        for (PasseggeroRequest p : prenotazioneRequest.getPasseggeri()){
            // Se il passeggero NON è nel database, lo aggiungo.
            Passeggero pass = passeggeroRepository.findByCf(p.getCf())
                    .orElseGet(() -> passeggeroRepository.save(passeggeroMapper.toPasseggero(p)));
            passeggeri.add(pass);
        }
        // Devo settare la data, il Cliente e lo Stato della Prenotazione.
        // La prenotazione di default, la metto in "IN_ATTESA".
        StatoPrenotazione statoPrenotazione = statoPrenotazioneRepository.findByNome("IN_ATTESA")
                .orElseThrow(() -> new RuntimeException("Errore: non sono riuscito a trovare lo stato default."));
        prenotazione.setCliente(cliente);
        prenotazione.setDataPrenotazione(LocalDateTime.now());
        prenotazione.setPasseggeri(passeggeri);
        prenotazione.setVolo(volo);
        prenotazione.setStatoPrenotazione(statoPrenotazione);

        return prenotazioneMapper.toPrenotazioneResponse(prenotazioneRepository.save(prenotazione));
    }

}
