package it.zthecris.aircompany.service;

import it.zthecris.aircompany.dto.request.VoloRequest;
import it.zthecris.aircompany.dto.response.VoloResponse;
import it.zthecris.aircompany.entity.Aereo;
import it.zthecris.aircompany.entity.Aeroporto;
import it.zthecris.aircompany.entity.StatoVolo;
import it.zthecris.aircompany.entity.Volo;
import it.zthecris.aircompany.exception.AereoNotFoundException;
import it.zthecris.aircompany.exception.AeroportoNotFoundException;
import it.zthecris.aircompany.exception.StatoVoloNotFoundException;
import it.zthecris.aircompany.exception.VoloNotFoundException;
import it.zthecris.aircompany.repository.AereoRepository;
import it.zthecris.aircompany.repository.AeroportoRepository;
import it.zthecris.aircompany.repository.StatoVoloRepository;
import it.zthecris.aircompany.repository.VoloRepository;
import it.zthecris.aircompany.utility.VoloMapper;
import jakarta.validation.constraints.Positive;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VoloService {
    private final VoloRepository voloRepository;
    private final VoloMapper voloMapper;
    private final AeroportoRepository aeroportoRepository;
    private final AereoRepository aereoRepository;
    private final StatoVoloRepository statoVoloRepository;

    public VoloService(VoloRepository voloRepository, VoloMapper voloMapper, AeroportoRepository aeroportoRepository, AereoRepository aereoRepository, StatoVoloRepository statoVoloRepository) {
        this.voloRepository = voloRepository;
        this.voloMapper = voloMapper;
        this.aeroportoRepository = aeroportoRepository;
        this.aereoRepository = aereoRepository;
        this.statoVoloRepository = statoVoloRepository;
    }

    /*
      ==================================================================
                              GET
      ==================================================================
     */
    public List<VoloResponse> getAll() {
        return voloRepository.findAll().stream().map(voloMapper::toVoloResponse).toList();
    }

    public VoloResponse getById(Integer id) {
        Volo volo = voloRepository.findById(id).orElseThrow(() -> new VoloNotFoundException("Volo con id " + id + " non trovato"));
        return voloMapper.toVoloResponse(volo);
    }


    /*
     ==================================================================
                             POST
     ==================================================================
    */

    /**
     * Metodo per aggiungere un nuovo volo al database. Un volo può esser aggiunto solo se:
     * <br>
     * 1. L'orario di arrivo è successivo a quello di partenza.<br>
     * 2. Gli aeroporti di partenza e destinazione esistono nel database<br>
     * 3. Gli aeroporti di partenza e destinazione non sono uguali.<br>
     * 4. Lo stato del volo esiste nel database.<br>
     * 5. L'aereo esiste nel database.<br>
     * Se tutti questi controlli sono superati, allora il volo viene aggiunto al database.
     * @param voloRequest il volo da aggiungere al database, fornito come oggetto VoloRequest.
     * @return Un oggetto VoloResponse che rappresenta il volo appena aggiunto al database.
     * @throws IllegalArgumentException se l'orario di arrivo non è successivo a quello di partenza, o se gli aeroporti di partenza e destinazione sono uguali.
     * @throws AeroportoNotFoundException se uno degli aeroporti di partenza o destinazione non esiste nel database.
     * @throws StatoVoloNotFoundException se lo stato del volo non esiste nel database.
     * @throws AereoNotFoundException se l'aereo specificato non esiste nel database.
     */
    @Transactional
    public VoloResponse addVolo(VoloRequest voloRequest) {
        // Il mapper setterà solo valori primitivi, poichè gli altri valori sono oggetti che devono essere presi dal database.
        Volo volo = voloMapper.toVolo(voloRequest);
        // Sull'oggetto volo settato dal mapper, applico dei controlli di integrità.
        //1. Controllo se le date e ora di partenza e arrivo sono coerenti.
        // Se l'orario di partenza è dopo l'orario di arrivo, lancio un'eccezione.
        if (!volo.getOrarioArrivo().isAfter(volo.getOrarioPartenza())) {
            throw new IllegalArgumentException(
                    "L'orario di arrivo deve essere successivo a quello di partenza."
            );
        }

        // Devo andare a vedere nel database le foreign key.
        // Se uno dei due aeroporti non esiste, allora vuol dire che non posso creare il volo e quindi devo lanciare un'eccezione.
        Aeroporto aeroportoPartenza = aeroportoRepository.findById(voloRequest.getCodiceAeroportoPartenza())
                .orElseThrow(() -> new AeroportoNotFoundException("L'aeroporto con il codice: " + voloRequest.getCodiceAeroportoPartenza() + " non è stato trovato."));

        Aeroporto aeroportoDestinazione = aeroportoRepository.findById(voloRequest.getCodiceAeroportoDestinazione())
                .orElseThrow(() -> new AeroportoNotFoundException("L'aeroporto con il codice: " + voloRequest.getCodiceAeroportoDestinazione() + " non è stato trovato."));
        // 2. Controllo se l'aeroporto di partenza e quello di destinazione sono uguali.
        if (aeroportoPartenza.getCodiceAeroporto().equals(aeroportoDestinazione.getCodiceAeroporto())) {
            throw new IllegalArgumentException(
                    "L'aeroporto di partenza e quello di destinazione non possono essere uguali."
            );
        }
        // Non permetto di mettere lo stato del volo a mano, ma lo prendo dal database (per evitare di sporcare la tabella).
        StatoVolo stato = statoVoloRepository.findByNome((voloRequest.getStato()))
                .orElseThrow(() -> new StatoVoloNotFoundException("Lo stato del volo con il nome: " + voloRequest.getStato() + " non è stato trovato."));
        // Ora cerco se l'aereo esiste, altrimenti lancio un'eccezione.
        Aereo aereo = aereoRepository.findById(voloRequest.getIdAereo()).orElseThrow(
                () -> new AereoNotFoundException("L'aereo con l'id: " + voloRequest.getIdAereo() + " non è stato trovato.")
        );
        // Continuo con la creazione del volo, settando gli oggetti presi dalle foreign key.
        volo.setAeroportoPartenza(aeroportoPartenza);
        volo.setAeroportoDestinazione(aeroportoDestinazione);
        volo.setStato(stato);
        volo.setAereo(aereo);
        // Salvo il volo nel database e ritorno la response.
        return voloMapper.toVoloResponse(voloRepository.save(volo));

    }

     /*
      ==================================================================
                              PUT
      ==================================================================
     */

    /**
     * Metodo per aggiornare un volo esistente nel database. La logica è simile a quella del metodo addVolo, ma con la differenza che controllo se il volo esiste già nel database.
     * Se il volo esiste, allora aggiorno i campi del volo con i valori del voloRequest.
     * @param id l'id del volo da aggiornare.
     * @param voloRequest l'oggetto VoloRequest contenente i nuovi valori del volo.
     * @return Un oggetto VoloResponse che rappresenta il volo appena aggiornato nel database.
     * @throws VoloNotFoundException se il volo con l'id specificato non esiste nel database.
     * @throws IllegalArgumentException se l'orario di arrivo non è successivo a quello di partenza, o se gli aeroporti di partenza e destinazione sono uguali.
     * @throws AeroportoNotFoundException se uno degli aeroporti di partenza o destinazione non esiste nel database.
     * @throws StatoVoloNotFoundException se lo stato del volo non esiste nel database.
     * @throws AereoNotFoundException se l'aereo specificato non esiste nel database.
     */
    @Transactional
    public VoloResponse updateVolo(Integer id, VoloRequest voloRequest) {
        Volo volo = voloRepository.findById(id).orElseThrow(() -> new VoloNotFoundException("Volo con id " + id + " non trovato"));
        // Aggiorno i campi del volo con i valori del voloRequest
        voloMapper.updateVoloFromRequest(volo, voloRequest);
        if (!volo.getOrarioArrivo().isAfter(volo.getOrarioPartenza())) {
            throw new IllegalArgumentException(
                    "L'orario di arrivo deve essere successivo a quello di partenza."
            );
        }
        // Stesso di addVolo, devo fare i controlli sulle foreign key.
        Aeroporto aeroportoPartenza = aeroportoRepository.findById(voloRequest.getCodiceAeroportoPartenza())
                .orElseThrow(() -> new AeroportoNotFoundException("L'aeroporto con il codice: " + voloRequest.getCodiceAeroportoPartenza() + " non è stato trovato."));
        Aeroporto aeroportoDestinazione = aeroportoRepository.findById(voloRequest.getCodiceAeroportoDestinazione())
                .orElseThrow(() -> new AeroportoNotFoundException("L'aeroporto con il codice: " + voloRequest.getCodiceAeroportoDestinazione() + " non è stato trovato."));
        if (aeroportoPartenza.getCodiceAeroporto().equals(aeroportoDestinazione.getCodiceAeroporto())) {
            throw new IllegalArgumentException(
                    "L'aeroporto di partenza e quello di destinazione non possono essere uguali."
            );
        }
        StatoVolo stato = statoVoloRepository.findByNome((voloRequest.getStato()))
                .orElseThrow(() -> new StatoVoloNotFoundException("Lo stato del volo con il nome: " + voloRequest.getStato() + " non è stato trovato."));
        Aereo aereo = aereoRepository.findById(voloRequest.getIdAereo()).orElseThrow(
                () -> new AereoNotFoundException("L'aereo con l'id: " + voloRequest.getIdAereo() + " non è stato trovato."));
        // Setto i campi aggiornati del volo con i valori delle foreign key.
        volo.setAeroportoPartenza(aeroportoPartenza);
        volo.setAeroportoDestinazione(aeroportoDestinazione);
        volo.setStato(stato);
        volo.setAereo(aereo);
        // Salvo il volo aggiornato nel database e ritorno la response.
        return voloMapper.toVoloResponse(voloRepository.save(volo));
    }
    // DA IMPLEMENTARE IL DELETE!!!!!!!!!!!!!!
    public Boolean deleteVolo(Integer id) {
        return true;
    }
     /*
      ==================================================================
                            DELETE
      ==================================================================
     */


}
