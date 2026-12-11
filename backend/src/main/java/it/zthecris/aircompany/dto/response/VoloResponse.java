package it.zthecris.aircompany.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class VoloResponse {
    private Integer id;
    private String numeroVolo;
    private AereoResponse aereo;
    private AeroportoResponse aeroportoPartenza;
    private AeroportoResponse aeroportoDestinazione;
    private String stato;
    private LocalDateTime orarioPartenza;
    private LocalDateTime orarioArrivo;
    private BigDecimal prezzoBase;
    private String valuta;


    public VoloResponse(Integer id, String numeroVolo, AereoResponse aereo, AeroportoResponse aeroportoPartenza, AeroportoResponse aeroportoDestinazione, String stato, LocalDateTime orarioPartenza, LocalDateTime orarioArrivo, BigDecimal prezzoBase, String valuta) {
        this.id = id;
        this.numeroVolo = numeroVolo;
        this.aereo = aereo;
        this.aeroportoPartenza = aeroportoPartenza;
        this.aeroportoDestinazione = aeroportoDestinazione;
        this.stato = stato;
        this.orarioPartenza = orarioPartenza;
        this.orarioArrivo = orarioArrivo;
        this.prezzoBase = prezzoBase;
        this.valuta = valuta;
    }

    public VoloResponse() {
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

    public AereoResponse getAereo() {
        return aereo;
    }

    public void setAereo(AereoResponse aereo) {
        this.aereo = aereo;
    }

    public AeroportoResponse getAeroportoPartenza() {
        return aeroportoPartenza;
    }

    public void setAeroportoPartenza(AeroportoResponse aeroportoPartenza) {
        this.aeroportoPartenza = aeroportoPartenza;
    }

    public AeroportoResponse getAeroportoDestinazione() {
        return aeroportoDestinazione;
    }

    public void setAeroportoDestinazione(AeroportoResponse aeroportoDestinazione) {
        this.aeroportoDestinazione = aeroportoDestinazione;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public LocalDateTime getOrarioPartenza() {
        return orarioPartenza;
    }

    public void setOrarioPartenza(LocalDateTime orarioPartenza) {
        this.orarioPartenza = orarioPartenza;
    }

    public LocalDateTime getOrarioArrivo() {
        return orarioArrivo;
    }

    public void setOrarioArrivo(LocalDateTime orarioArrivo) {
        this.orarioArrivo = orarioArrivo;
    }

    public BigDecimal getPrezzoBase() {
        return prezzoBase;
    }

    public void setPrezzoBase(BigDecimal prezzoBase) {
        this.prezzoBase = prezzoBase;
    }

    public String getValuta() {
        return valuta;
    }

    public void setValuta(String valuta) {
        this.valuta = valuta;
    }
}

