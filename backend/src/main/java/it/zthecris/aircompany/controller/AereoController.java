package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.response.AereoResponse;
import it.zthecris.aircompany.service.AereoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/aerei")
public class AereoController {
    private final AereoService aereoService;

    public AereoController(AereoService aereoService) {
        this.aereoService = aereoService;
    }

    @GetMapping
    public ResponseEntity<List<AereoResponse>> getAll(){
        return ResponseEntity.ok(aereoService.getAll());
    }
    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<AereoResponse>> getByNome(@PathVariable String nome) {
        return ResponseEntity.ok(aereoService.getByNome(nome));
    }
}
