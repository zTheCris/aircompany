package it.zthecris.aircompany.service;

import it.zthecris.aircompany.dto.request.AereoRequest;
import it.zthecris.aircompany.dto.response.AereoResponse;
import it.zthecris.aircompany.entity.Aereo;
import it.zthecris.aircompany.exception.AereoAlreadyExistsException;
import it.zthecris.aircompany.exception.AereoNotFoundException;
import it.zthecris.aircompany.repository.AereoRepository;
import it.zthecris.aircompany.utility.AereoMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AereoService {
    public final AereoRepository aereoRepository;
    public final AereoMapper aereoMapper;

    public AereoService(AereoRepository aereoRepository, AereoMapper aereoMapper) {
        this.aereoRepository = aereoRepository;
        this.aereoMapper = aereoMapper;
    }

    public List<AereoResponse> getAll() {
        return aereoRepository.findAll().stream().map(aereoMapper::toAereoResponse).toList();
    }

    public List<AereoResponse> getByNome(String nome) {
        List<Aereo> aereiByNome = aereoRepository.findByNomeContainingIgnoreCase(nome);
        if (aereiByNome.isEmpty())
            throw new AereoNotFoundException("Nessun aereo trovato.");
        return aereiByNome.stream().map(aereoMapper::toAereoResponse).toList();
    }
    public List<AereoResponse> getByProduttore(
            @NotBlank String produttore){
        List<Aereo> aereiByProduttore = aereoRepository.findByProduttoreContainingIgnoreCase((produttore));
        if(aereiByProduttore.isEmpty())
            throw new AereoNotFoundException("Nessun aereo trovato.");
        return aereiByProduttore.stream().map(aereoMapper::toAereoResponse).toList();
    }
    public AereoResponse getById(Integer id) {
        Aereo aereo = aereoRepository.findById(id)
                .orElseThrow(() -> new AereoNotFoundException("Aereo con id "+ id + " non trovato."));
        return aereoMapper.toAereoResponse(aereo);
    }

    @Transactional
    public AereoResponse addAereo(AereoRequest aereoRequest) {
        if (aereoRepository.existsByCodiceRegistrazione((aereoRequest.getCodiceRegistrazione())))
            throw new AereoAlreadyExistsException("L'aereo già esiste.");
        Aereo aereo = aereoMapper.toAereo(aereoRequest);
        return aereoMapper.toAereoResponse(aereoRepository.save(aereo));
    }

    @Transactional
    public AereoResponse modificaAereo(Integer id, AereoRequest aereoRequest){
        Aereo aereo = aereoRepository.findById(id)
                .orElseThrow(()-> new AereoNotFoundException("Aereo non trovato."));
        // Aggiorno i valori di Aereo tramite i setter, Hibernate terrà traccia delle modifiche.
        aereoMapper.aggiornaCampiAereo(aereo,aereoRequest);
        // Non serve fare un altra volta la save. Quando faccio la findById, Hibernate sincroinzza internamente il record dell'aereo del Database con l'oggetto Java.
        return aereoMapper.toAereoResponse(aereo);
    }


    public Boolean deleteById(Integer id) {
        // Controllo se l'aereo con quell'id esiste
        Aereo aereo = aereoRepository.findById(id)
                .orElseThrow(()-> new AereoNotFoundException("Aereo non trovato."));
        // Ora: Se l'Aereo è presente in altri record, ...

        return true;
    }
}
