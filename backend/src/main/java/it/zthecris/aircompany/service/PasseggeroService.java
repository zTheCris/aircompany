package it.zthecris.aircompany.service;

import it.zthecris.aircompany.dto.response.PasseggeroResponse;
import it.zthecris.aircompany.repository.PasseggeroRepository;
import it.zthecris.aircompany.utility.PasseggeroMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PasseggeroService {
    private final PasseggeroRepository passeggeroRepository;
    private final PasseggeroMapper passeggeroMapper;


    public PasseggeroService(PasseggeroRepository passeggeroRepository, PasseggeroMapper passeggeroMapper) {
        this.passeggeroRepository = passeggeroRepository;
        this.passeggeroMapper = passeggeroMapper;
    }
    public List<PasseggeroResponse> getAll(){
        return passeggeroRepository.findAll().stream().map(passeggeroMapper::toPasseggeroResponse).toList();
    }
}
