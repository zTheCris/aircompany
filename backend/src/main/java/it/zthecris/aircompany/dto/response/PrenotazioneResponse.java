package it.zthecris.aircompany.dto.response;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class PrenotazioneResponse {
    private Integer id;
    private LocalDateTime dataPrenotazione;
    private String statoPrenotazione;
    private Set<ClienteResponse> passeggeri = new HashSet<>();

    public PrenotazioneResponse(Integer id, LocalDateTime dataPrenotazione, String statoPrenotazione, Set<ClienteResponse> passeggeri) {
        this.id = id;
        this.dataPrenotazione = dataPrenotazione;
        this.statoPrenotazione = statoPrenotazione;
        this.passeggeri = passeggeri;
    }

    public PrenotazioneResponse() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getDataPrenotazione() {
        return dataPrenotazione;
    }

    public void setDataPrenotazione(LocalDateTime dataPrenotazione) {
        this.dataPrenotazione = dataPrenotazione;
    }

    public String getStatoPrenotazione() {
        return statoPrenotazione;
    }

    public void setStatoPrenotazione(String statoPrenotazione) {
        this.statoPrenotazione = statoPrenotazione;
    }

    public Set<ClienteResponse> getPasseggeri() {
        return passeggeri;
    }

    public void setPasseggeri(Set<ClienteResponse> passeggeri) {
        this.passeggeri = passeggeri;
    }
}
