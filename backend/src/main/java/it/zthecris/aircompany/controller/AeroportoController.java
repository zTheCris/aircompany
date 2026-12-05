package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.request.AeroportoRequest;
import it.zthecris.aircompany.dto.response.AeroportoResponse;
import it.zthecris.aircompany.service.AeroportoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aeroporti")
@Validated
public class AeroportoController {
    private final AeroportoService aeroportoService;

    public AeroportoController(AeroportoService aeroportoService) {
        this.aeroportoService = aeroportoService;
    }

    /*
      ==================================================================
                              GET
      ==================================================================
     */

    @GetMapping
    public ResponseEntity<List<AeroportoResponse>> getAll() {
        return ResponseEntity.ok(aeroportoService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AeroportoResponse> getById(
            @PathVariable
            @NotBlank
            @Size(max = 3, message = "L'ID dell'Aeroporto non può avere più di 3 lettere.")
            String id)
    {
        return ResponseEntity.ok(aeroportoService.getById(id));
    }

     /*
      ==================================================================
                              POST
      ==================================================================
     */
     @PostMapping
     public ResponseEntity<AeroportoResponse> addAeroporto(@Valid @RequestBody AeroportoRequest aeroportoRequest) {
         return ResponseEntity.ok(aeroportoService.addAeroporto(aeroportoRequest));
     }

     /*
      ==================================================================
                              PUT
      ==================================================================
     */
     @PutMapping
    public ResponseEntity<AeroportoResponse> modificaAeroporto(@Valid @RequestBody AeroportoRequest aeroportoRequest) {
        return ResponseEntity.ok(aeroportoService.modificaAeroporto(aeroportoRequest));
    }
     /*
      ==================================================================
                            DELETE
      ==================================================================
     */
    @DeleteMapping("/{codiceAeroporto}")
    public ResponseEntity<Boolean> deleteAeroporto(
            @PathVariable
            @NotBlank
            @Size(max = 3, message = "Il codice dell'aeroporto non può avere più di 3 lettere.")
            String codiceAeroporto) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(aeroportoService.deleteAeroporto(codiceAeroporto));
    }
}

