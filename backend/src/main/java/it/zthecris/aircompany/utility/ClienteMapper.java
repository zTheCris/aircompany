package it.zthecris.aircompany.utility;

import it.zthecris.aircompany.dto.request.ClienteRequest;
import it.zthecris.aircompany.dto.response.ClienteResponse;
import it.zthecris.aircompany.entity.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {
    public Cliente toCliente(ClienteRequest clienteRequest){
        Cliente cliente = new Cliente();
        cliente.setCf(clienteRequest.getCf());
        cliente.setNome(clienteRequest.getNome());
        cliente.setCognome(clienteRequest.getCognome());
        cliente.setData(clienteRequest.getData());
        return cliente;
    }
    public ClienteResponse toClienteResponse(Cliente cliente){
        return new ClienteResponse(
                cliente.getCf(),
                cliente.getNome(),
                cliente.getCognome(),
                cliente.getData()
        );
    }
    public void updateCliente(Cliente cliente, ClienteResponse clienteResponse){
        cliente.setNome(clienteResponse.getNome());
        cliente.setCognome(clienteResponse.getCognome());
        cliente.setData(clienteResponse.getData());
    }
}
