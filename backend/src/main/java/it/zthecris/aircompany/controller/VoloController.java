package it.zthecris.aircompany.controller;

import it.zthecris.aircompany.dto.request.VoloRequest;
import it.zthecris.aircompany.dto.response.VoloResponse;
import it.zthecris.aircompany.service.VoloService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/voli")
@Validated
public class VoloController {
    private final VoloService voloService;

    public VoloController(VoloService voloService) {
        this.voloService = voloService;
    }

    /*
      ==================================================================
                              GET
      ==================================================================
     */
    @GetMapping
    public ResponseEntity<List<VoloResponse>> getAllVoli() {
        return ResponseEntity.ok(voloService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VoloResponse> getVoloById(@PathVariable @Positive Integer id) {
        return ResponseEntity.ok(voloService.getById(id));
    }
     /*
      ==================================================================
                              POST
      ==================================================================
     */

    @PostMapping
    public ResponseEntity<VoloResponse> addVolo(@Valid @RequestBody VoloRequest voloRequest) {
        return ResponseEntity.ok(voloService.addVolo(voloRequest));
    }

    /*
     ==================================================================
                             PUT
     ==================================================================
    */
    @PutMapping("/{id}")
    public ResponseEntity<VoloResponse> updateVolo(@PathVariable @Positive Integer id,
                                                   @Valid @RequestBody VoloRequest voloRequest) {
        return ResponseEntity.ok(voloService.updateVolo(id, voloRequest));
    }


     /*
      ==================================================================
                            DELETE
      ==================================================================
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteVolo(@PathVariable @Positive Integer id) {
        return ResponseEntity.ok(voloService.deleteVolo(id));
    }
}
