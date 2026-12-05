package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.response.ClienteResponse;
import it.zthecris.aircompany.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clienti")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }
    /*
      ==================================================================
                              GET
      ==================================================================
     */
    @GetMapping
    public ResponseEntity<List<ClienteResponse>> getAll(){
        return ResponseEntity.ok(clienteService.getAll());
    }

     /*
      ==================================================================
                              POST
      ==================================================================
     */



     /*
      ==================================================================
                              PUT
      ==================================================================
     */




     /*
      ==================================================================
                            DELETE
      ==================================================================
     */
}
