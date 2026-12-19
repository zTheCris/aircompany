package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.request.PagamentoRequest;
import it.zthecris.aircompany.dto.response.PagamentoResponse;
import it.zthecris.aircompany.service.PagamentoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagamenti")
@Validated
public class PagamentoController {
    private final PagamentoService pagamentoService;

    public PagamentoController(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }
    /*
      ==================================================================
                              GET
      ==================================================================
     */

    /**
     * Endpoint per ottenere tutti i pagamenti associati ad una prenotazione.
     * Una prenotazione può avere più pagamenti associati, ad esempio in caso di tentativi di pagamento falliti.
     * @param idPrenotazione
     * @return
     */
    @GetMapping("prenotazione/{idPrenotazione}")
    public ResponseEntity<List<PagamentoResponse>> getPagamentiByPrenotazione(@PathVariable @NotNull @Positive Integer idPrenotazione) {
        return ResponseEntity.ok(pagamentoService.getPagamentiByPrenotazione(idPrenotazione));
    }
    @GetMapping
    public ResponseEntity<List<PagamentoResponse>> getAll(){
        return ResponseEntity.ok(pagamentoService.getAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<PagamentoResponse> getById(@PathVariable @NotNull @Positive Integer id){
        return ResponseEntity.ok(pagamentoService.getById(id));
    }

     /*
      ==================================================================
                              POST
      ==================================================================
     */

    /**
     * Endpoint per aggiungere un pagamento ad una prenotazione esistente. Un pagamento può essere aggiunto solo se la prenotazione è in stato "In attesa di pagamento".
     * Il metodo simula l'aggiunta di un pagamento, attraverso un provider esterno, che restituisce un codice di transazione.
     * 
     * @param idPrenotazione
     * @param pagamentoRequest
     * @return
     */
     @PostMapping("prenotazione/{idPrenotazione}")
     public ResponseEntity<PagamentoResponse> addPagamento(@PathVariable @NotNull @Positive Integer idPrenotazione, @Valid @RequestBody PagamentoRequest pagamentoRequest) {
         return ResponseEntity.ok(pagamentoService.addPagamento(idPrenotazione, pagamentoRequest));
     }


     /*
      ==================================================================
                              PUT
      ==================================================================
     */

    @PutMapping("/{id}/{esito}")
    public ResponseEntity<PagamentoResponse> esitoPagamento(@PathVariable @NotNull @Positive Integer id, @PathVariable @NotBlank(message = "L'esito del pagamento non è stato inserito.") String esito){
        return ResponseEntity.ok(pagamentoService.esitoPagamento(id,esito));
    }


     /*
      ==================================================================
                            DELETE
      ==================================================================
     */
    @DeleteMapping("/{idPagamento}")
    public ResponseEntity<PagamentoResponse> annullaPagamento(@PathVariable @NotNull @Positive Integer idPagamento){
        return ResponseEntity.ok(pagamentoService.annullaPagamento(idPagamento));
    }
}
