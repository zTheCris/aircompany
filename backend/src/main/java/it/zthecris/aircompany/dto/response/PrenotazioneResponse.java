package it.zthecris.aircompany.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class PrenotazioneResponse {
    private Integer id;
    private String numeroVolo;
    private String aeroportoPartenza;
    private String aeroportoDestinazione;
    private LocalDateTime dataPrenotazione;
    private String statoPrenotazione;
    private ClienteResponse clienteCreatore;
    private Set<PasseggeroResponse> passeggeri = new HashSet<>();
    private BigDecimal prezzoPrenotato;
    private BigDecimal importoTotale;
    private String valuta;


    public PrenotazioneResponse(Integer id, String numeroVolo, String aeroportoPartenza, String aeroportoDestinazione, LocalDateTime dataPrenotazione, String statoPrenotazione, ClienteResponse clienteCreatore, Set<PasseggeroResponse> passeggeri, BigDecimal prezzoPrenotato, BigDecimal importoTotale, String valuta) {
        this.id = id;
        this.numeroVolo = numeroVolo;
        this.aeroportoPartenza = aeroportoPartenza;
        this.aeroportoDestinazione = aeroportoDestinazione;
        this.dataPrenotazione = dataPrenotazione;
        this.statoPrenotazione = statoPrenotazione;
        this.clienteCreatore = clienteCreatore;
        this.passeggeri = passeggeri;
        this.prezzoPrenotato = prezzoPrenotato;
        this.importoTotale = importoTotale;
        this.valuta = valuta;
    }

    public PrenotazioneResponse() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumeroVolo() {
        return numeroVolo;
    }

    public void setNumeroVolo(String numeroVolo) {
        this.numeroVolo = numeroVolo;
    }

    public String getAeroportoPartenza() {
        return aeroportoPartenza;
    }

    public void setAeroportoPartenza(String aeroportoPartenza) {
        this.aeroportoPartenza = aeroportoPartenza;
    }

    public String getAeroportoDestinazione() {
        return aeroportoDestinazione;
    }

    public void setAeroportoDestinazione(String aeroportoDestinazione) {
        this.aeroportoDestinazione = aeroportoDestinazione;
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

    public ClienteResponse getClienteCreatore() {
        return clienteCreatore;
    }

    public void setClienteCreatore(ClienteResponse clienteCreatore) {
        this.clienteCreatore = clienteCreatore;
    }

    public Set<PasseggeroResponse> getPasseggeri() {
        return passeggeri;
    }

    public void setPasseggeri(Set<PasseggeroResponse> passeggeri) {
        this.passeggeri = passeggeri;
    }

    public BigDecimal getPrezzoPrenotato() {
        return prezzoPrenotato;
    }

    public void setPrezzoPrenotato(BigDecimal prezzoPrenotato) {
        this.prezzoPrenotato = prezzoPrenotato;
    }

    public BigDecimal getImportoTotale() {
        return importoTotale;
    }

    public void setImportoTotale(BigDecimal importoTotale) {
        this.importoTotale = importoTotale;
    }

    public String getValuta() {
        return valuta;
    }

    public void setValuta(String valuta) {
        this.valuta = valuta;
    }
}
