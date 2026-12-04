package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.response.AeroportoResponse;
import it.zthecris.aircompany.service.AeroportoService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/aeroporti")
@Validated
public class AeroportoController {
    private final AeroportoService aeroportoService;

    public AeroportoController(AeroportoService aeroportoService) {
        this.aeroportoService = aeroportoService;
    }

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

}

