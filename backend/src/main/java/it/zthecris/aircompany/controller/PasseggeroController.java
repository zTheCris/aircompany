package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.response.PasseggeroResponse;
import it.zthecris.aircompany.service.PasseggeroService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/passeggeri")
@Validated
public class PasseggeroController {
    private final PasseggeroService passeggeroService;

    public PasseggeroController(PasseggeroService passeggeroService) {
        this.passeggeroService = passeggeroService;
    }

    @GetMapping
    public ResponseEntity<List<PasseggeroResponse>> getAll(){
        return ResponseEntity.ok(passeggeroService.getAll());
    }
}
