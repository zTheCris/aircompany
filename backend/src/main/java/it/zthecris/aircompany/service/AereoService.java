package it.zthecris.aircompany.service;

import it.zthecris.aircompany.dto.request.AereoRequest;
import it.zthecris.aircompany.dto.response.AereoResponse;
import it.zthecris.aircompany.entity.Aereo;
import it.zthecris.aircompany.exception.AereoAlreadyExistsException;
import it.zthecris.aircompany.exception.AereoNotFoundException;
import it.zthecris.aircompany.repository.AereoRepository;
import it.zthecris.aircompany.utility.AereoMapper;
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
    public List<AereoResponse> getByProduttore(String produttore){
        List<Aereo> aereiByProduttore = aereoRepository.findByProduttoreContainingIgnoreCase((produttore));
        if(aereiByProduttore.isEmpty())
            throw new AereoNotFoundException("Nessun aereo trovato.");
        return aereiByProduttore.stream().map(aereoMapper::toAereoResponse).toList();
    }


    @Transactional
    public AereoResponse addAereo(AereoRequest aereoRequest) {
        if (aereoRepository.existsByCodiceRegistrazione((aereoRequest.getCodiceRegistrazione())))
            throw new AereoAlreadyExistsException("L'aereo già esiste.");
        Aereo aereo = aereoMapper.toAereo(aereoRequest);
        return aereoMapper.toAereoResponse(aereoRepository.save(aereo));
    }
}
