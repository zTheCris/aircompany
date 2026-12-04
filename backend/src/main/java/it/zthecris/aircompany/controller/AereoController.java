package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.request.AereoRequest;
import it.zthecris.aircompany.dto.response.AereoResponse;
import it.zthecris.aircompany.service.AereoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aerei")
// L'annotazione Validated va messa quando la Validation viene fatta anche su classi senza Validation, come le classi Wrapper.
@Validated
public class AereoController {
    private final AereoService aereoService;

    public AereoController(AereoService aereoService) {
        this.aereoService = aereoService;
    }

    /*
    =========================================
                    GET
    =========================================
     */
    @GetMapping
    public ResponseEntity<List<AereoResponse>> getAll(){
        return ResponseEntity.ok(aereoService.getAll());
    }
    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<AereoResponse>> getByNome(@PathVariable String nome) {
        return ResponseEntity.ok(aereoService.getByNome(nome));
    }
    @GetMapping("/produttore/{produttore}")
    public ResponseEntity<List<AereoResponse>> getByProduttore(@PathVariable String produttore) {
        return ResponseEntity.ok(aereoService.getByProduttore(produttore));
    }
    @GetMapping("/id/{id}")
    public ResponseEntity<AereoResponse> getById(@PathVariable @Positive Integer id) {
        return ResponseEntity.ok(aereoService.getById(id));
    }


    /*
    =========================================
                    POST
    =========================================
     */
    @PostMapping
    public ResponseEntity<AereoResponse> addAereo(@Valid @RequestBody AereoRequest aereoRequest){
        return ResponseEntity.ok(aereoService.addAereo(aereoRequest));
    }

    /*
    =========================================
                    PUT
    =========================================
     */
    @PutMapping("/{id}")
    public ResponseEntity<AereoResponse> modificaAereo(@PathVariable @Positive Integer id,@Valid @RequestBody AereoRequest aereoRequest){
        return ResponseEntity.ok(aereoService.modificaAereo(id,aereoRequest));
    }
    /*
    =========================================
                    DELETE
    =========================================
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteById(@PathVariable @Positive Integer id){
        return ResponseEntity.ok(aereoService.deleteById(id));
    }
}
