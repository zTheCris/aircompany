package it.zthecris.aircompany.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.HashSet;
import java.util.Set;

public class PrenotazioneRequest {
    @NotNull(message = "L'ID del volo non è stato inserito.")
    private Integer idVolo;
    @NotEmpty(message = "Non sono stati inseriti passeggeri.")
    @Valid // richiama la validation per ogni oggetto.
    private Set<PasseggeroRequest> passeggeri = new HashSet<>();
    // Il cliente creatore deve essere recuperato tramite autenticazione, non può deciderlo il Client.

    public PrenotazioneRequest(Integer idVolo, Set<PasseggeroRequest> passeggeri) {
        this.idVolo = idVolo;
        this.passeggeri = passeggeri;
    }

    public PrenotazioneRequest() {
    }

    public Integer getIdVolo() {
        return idVolo;
    }

    public void setCodiceVolo(Integer idVolo) {
        this.idVolo = idVolo;
    }

    public Set<PasseggeroRequest> getPasseggeri() {
        return passeggeri;
    }

    public void setPasseggeri(Set<PasseggeroRequest> passeggeri) {
        this.passeggeri = passeggeri;
    }
}
