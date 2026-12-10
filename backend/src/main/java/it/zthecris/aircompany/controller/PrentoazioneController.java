package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.request.PrenotazioneRequest;
import it.zthecris.aircompany.dto.response.PrenotazioneResponse;
import it.zthecris.aircompany.service.PrenotazioneService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prenotazioni")
public class PrentoazioneController {
    private final PrenotazioneService prenotazioneService;

    public PrentoazioneController(PrenotazioneService prenotazioneService) {
        this.prenotazioneService = prenotazioneService;
    }

    @GetMapping
    public ResponseEntity<List<PrenotazioneResponse>> getAll(){
        return ResponseEntity.ok(prenotazioneService.getAll());
    }
    @PostMapping
    public ResponseEntity<PrenotazioneResponse> addPrenotazione(@Valid @RequestBody PrenotazioneRequest prenotazioneRequest){
        return ResponseEntity.ok(prenotazioneService.addPrenotazione(prenotazioneRequest));
    }
}
