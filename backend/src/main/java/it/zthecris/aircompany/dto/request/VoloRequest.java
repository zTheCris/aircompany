package it.zthecris.aircompany.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Alla creazione di un Volo, è necessario specificare il Prezzo base di quest'ultimo.
 * Questo perchè, durante la prenotazione, viene simulato un "prezzo dinamico" in base a quanti passeggeri si trovano nel volo.
 *
 */
public class VoloRequest {
    @NotBlank(message = "Il numero di volo non è stato inserito.")
    @Size (max = 6, message = "Il numero del volo non può superare i 6 caratteri.")
    private String numeroVolo;
    @NotBlank(message = "Il codice dell'aeroporto di partenza non è stato inserito.")
    @Size(min = 3, max = 3, message = "Il codice dell'aeroporto di partenza deve contenere 3 caratteri.")
    private String codiceAeroportoPartenza;
    @NotBlank(message = "Il codice dell'aeroporto di destinazione non è stato inserito.")
    @Size(min = 3, max = 3, message = "Il codice dell'aeroporto di destinazione deve contenere 3 caratteri.")
    private String codiceAeroportoDestinazione;
    @NotBlank(message = "Lo stato del volo non è stato inserire")
    private String stato;
    @NotNull(message = "L'ID dell'aereo del volo non è stato inserito.")
    private Integer idAereo;
    @NotNull(message = "L'orario di partenza del volo non è stato inserito.")
    private LocalDateTime orarioPartenza;
    @NotNull(message = "L'orario di destinazione del volo non è stato inserito.")
    private LocalDateTime orarioArrivo;
    @NotNull(message = "Il prezzo base del volo non è stato inserito.")
    @Positive(message = "Il prezzo base del volo deve essere valido.")
    private BigDecimal prezzoBase;
    @NotBlank(message = "La valuta del prezzo base del volo non è stata inserita.")
    @Size(max = 3,min = 3,message = "La valuta deve essere valida. Esempio: EUR, USD, YEN")
    private String valuta;


    public VoloRequest(String numeroVolo, String codiceAeroportoPartenza, String codiceAeroportoDestinazione, String stato, Integer idAereo, LocalDateTime orarioPartenza, LocalDateTime orarioArrivo, BigDecimal prezzoBase, String valuta) {
        this.numeroVolo = numeroVolo;
        this.codiceAeroportoPartenza = codiceAeroportoPartenza;
        this.codiceAeroportoDestinazione = codiceAeroportoDestinazione;
        this.stato = stato;
        this.idAereo = idAereo;
        this.orarioPartenza = orarioPartenza;
        this.orarioArrivo = orarioArrivo;
        this.prezzoBase = prezzoBase;
        this.valuta = valuta;
    }

    public VoloRequest() {
    }

    public String getNumeroVolo() {
        return numeroVolo;
    }

    public void setNumeroVolo(String numeroVolo) {
        this.numeroVolo = numeroVolo;
    }

    public String getCodiceAeroportoPartenza() {
        return codiceAeroportoPartenza;
    }

    public void setCodiceAeroportoPartenza(String codiceAeroportoPartenza) {
        this.codiceAeroportoPartenza = codiceAeroportoPartenza;
    }

    public String getCodiceAeroportoDestinazione() {
        return codiceAeroportoDestinazione;
    }

    public void setCodiceAeroportoDestinazione(String codiceAeroportoDestinazione) {
        this.codiceAeroportoDestinazione = codiceAeroportoDestinazione;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public Integer getIdAereo() {
        return idAereo;
    }

    public void setIdAereo(Integer idAereo) {
        this.idAereo = idAereo;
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
