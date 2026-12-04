package it.zthecris.aircompany.service;

import it.zthecris.aircompany.dto.response.AeroportoResponse;
import it.zthecris.aircompany.repository.AeroportoRepository;
import it.zthecris.aircompany.utility.AeroportoMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AeroportoService {
    private final AeroportoRepository aeroportoRepository;
    private final AeroportoMapper aeroportoMapper;

    public AeroportoService(AeroportoRepository aeroportoRepository, AeroportoMapper aeroportoMapper) {
        this.aeroportoRepository = aeroportoRepository;
        this.aeroportoMapper = aeroportoMapper;
    }
    public List<AeroportoResponse> getAll(){
        return aeroportoRepository.findAll().stream().map(aeroportoMapper::toAeroportoResponse).toList();
    }
}
