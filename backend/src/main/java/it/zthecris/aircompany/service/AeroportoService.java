package it.zthecris.aircompany.service;

import it.zthecris.aircompany.dto.request.AeroportoRequest;
import it.zthecris.aircompany.dto.response.AeroportoResponse;
import it.zthecris.aircompany.entity.Aeroporto;
import it.zthecris.aircompany.exception.AeroportoAlreadyExistsException;
import it.zthecris.aircompany.exception.AeroportoNotFoundException;
import it.zthecris.aircompany.repository.AeroportoRepository;
import it.zthecris.aircompany.utility.AeroportoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AeroportoService {
    private final AeroportoRepository aeroportoRepository;
    private final AeroportoMapper aeroportoMapper;

    public AeroportoService(AeroportoRepository aeroportoRepository, AeroportoMapper aeroportoMapper) {
        this.aeroportoRepository = aeroportoRepository;
        this.aeroportoMapper = aeroportoMapper;
    }

    /*
      ==================================================================
                              GET
      ==================================================================
     */
    public List<AeroportoResponse> getAll() {
        return aeroportoRepository.findAll().stream().map(aeroportoMapper::toAeroportoResponse).toList();
    }

    public AeroportoResponse getById(String id) {
        Aeroporto aeroporto = aeroportoRepository.findById(id)
                .orElseThrow(() -> new AeroportoNotFoundException("L'aeroporto con id " + id + " non è stato trovato."));
        return aeroportoMapper.toAeroportoResponse(aeroporto);
    }

     /*
      ==================================================================
                              POST
      ==================================================================
     */
    @Transactional
    public AeroportoResponse addAeroporto(AeroportoRequest aeroportoRequest){
        if(aeroportoRepository.findById(aeroportoRequest.getCodiceAeroporto()).isPresent())
            throw new AeroportoAlreadyExistsException("L'aeroporto già esiste. Usare il metodo per l'aggiornamento.");
        Aeroporto aeroporto = aeroportoMapper.toAeroporto(aeroportoRequest);
        return aeroportoMapper.toAeroportoResponse(aeroportoRepository.save(aeroporto));
    }


     /*
      ==================================================================
                              PUT
      ==================================================================
     */

    @Transactional
    public AeroportoResponse modificaAeroporto(AeroportoRequest aeroportoRequest){
        Aeroporto aeroporto = aeroportoRepository.findById(aeroportoRequest.getCodiceAeroporto())
                .orElseThrow(()-> new AeroportoNotFoundException("L'aeroporto non è stato trovato. Usare il metodo di aggiunta."));
        aeroportoMapper.updateAeroporto(aeroporto,aeroportoRequest);
        return aeroportoMapper.toAeroportoResponse(aeroportoRepository.save(aeroporto));
    }
     /*
      ==================================================================
                            DELETE
      ==================================================================
     */

    @Transactional
    public Boolean deleteAeroporto(String codiceAeroporto){
        return true;
    }

}
