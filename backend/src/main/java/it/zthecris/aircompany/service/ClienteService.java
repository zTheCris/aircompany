package it.zthecris.aircompany.service;

import it.zthecris.aircompany.dto.response.ClienteResponse;
import it.zthecris.aircompany.entity.Cliente;
import it.zthecris.aircompany.exception.ClienteNotFoundException;
import it.zthecris.aircompany.repository.ClienteRepository;
import it.zthecris.aircompany.utility.ClienteMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;


    public ClienteService(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }
    public ClienteResponse getByCf(String cf){
        Cliente cliente = clienteRepository.findById(cf)
                .orElseThrow(() ->  new ClienteNotFoundException("Cliente non trovato."));
        return clienteMapper.toClienteResponse(cliente);
    }
    public List<ClienteResponse> getAll(){
        return clienteRepository.findAll().stream().map(clienteMapper::toClienteResponse).toList();
    }
    

}
