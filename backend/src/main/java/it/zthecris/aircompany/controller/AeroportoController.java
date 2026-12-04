package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.response.AeroportoResponse;
import it.zthecris.aircompany.service.AeroportoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/aeroporti")
public class AeroportoController {
    private final AeroportoService aeroportoService;

    public AeroportoController(AeroportoService aeroportoService) {
        this.aeroportoService = aeroportoService;
    }

    @GetMapping
    public ResponseEntity<List<AeroportoResponse>> getAll(){
        return ResponseEntity.ok(aeroportoService.getAll());
    }
    
}
