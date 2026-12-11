package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.request.PrenotazioneRequest;
import it.zthecris.aircompany.dto.response.PrenotazioneResponse;
import it.zthecris.aircompany.service.PagamentoService;
import it.zthecris.aircompany.service.PrenotazioneService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prenotazioni")
@Validated
public class PrenotazioneController {
    private final PrenotazioneService prenotazioneService;

    public PrenotazioneController(PrenotazioneService prenotazioneService, PagamentoService pagamentoService) {
        this.prenotazioneService = prenotazioneService;
    }

    /*
      ==================================================================
                              GET
      ==================================================================
     */
    @GetMapping
    public ResponseEntity<List<PrenotazioneResponse>> getAll() {
        return ResponseEntity.ok(prenotazioneService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrenotazioneResponse> getById(@PathVariable @NotNull @Positive Integer id) {
        return ResponseEntity.ok(prenotazioneService.getById(id));
    }

    @GetMapping("/passeggero/{cf}")
    public ResponseEntity<List<PrenotazioneResponse>> getByCfPasseggero(@PathVariable @NotBlank String cf) {
        return ResponseEntity.ok(prenotazioneService.getByCfPasseggero(cf));
    }

    @GetMapping("/cliente")
    public ResponseEntity<List<PrenotazioneResponse>> getByCfCliente() {
        return ResponseEntity.ok(prenotazioneService.getByCliente());
    }


 /*
  ==================================================================
                          POST
  ==================================================================
 */

    @PostMapping
    public ResponseEntity<PrenotazioneResponse> addPrenotazione(@Valid @RequestBody PrenotazioneRequest prenotazioneRequest) {
        return ResponseEntity.ok(prenotazioneService.addPrenotazione(prenotazioneRequest));
    }

    /**
     * Endpoint per aggiungere il pagamento ad una prenotazione esistente.
     */

    /*
     ==================================================================
                             PUT
     ==================================================================
    */
    @PutMapping("/{id}")
    public ResponseEntity<PrenotazioneResponse> updatePrenotazione(@PathVariable @NotNull @Positive Integer id, @Valid @RequestBody PrenotazioneRequest prenotazioneRequest) {
        return ResponseEntity.ok(prenotazioneService.modificaPrenotazione(id, prenotazioneRequest));
    }

 /*
  ==================================================================
                        DELETE
  ==================================================================
 */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePrenotazione(@PathVariable @NotNull @Positive Integer id) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(prenotazioneService.deletePrenotazione(id));
    }
}
