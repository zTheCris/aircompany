package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.request.AereoRequest;
import it.zthecris.aircompany.dto.response.AereoResponse;
import it.zthecris.aircompany.service.AereoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aerei")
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

    /*
    =========================================
                    POST
    =========================================
     */
    @PostMapping
    public ResponseEntity<AereoResponse> addAereo(@RequestBody AereoRequest aereoRequest){
        return ResponseEntity.ok(aereoService.addAereo(aereoRequest));
    }

    /*
    =========================================
                    PUT
    =========================================
     */

    /*
    =========================================
                    DELETE
    =========================================
     */
}
