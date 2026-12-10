package it.zthecris.aircompany.dto.request;

import it.zthecris.aircompany.enums.TipoDocumento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class PasseggeroRequest {
    @NotBlank(message = "Il codice fiscale del passeggero non è stato inserito.")
    @Size(max = 16,min = 16, message = "Il codice fiscale inserito è invalido.")
    private String cf;

    @NotBlank(message = "Il nome del passeggero non è stato inserito.")
    private String nome;

    @NotBlank(message = "Il cognome del passeggero non è stato inserito.")
    private String cognome;

    @NotNull(message = "La data di nascita del passeggero non è stata inserita.")
    @Past(message = "La data inserita è invalida.")
    private LocalDate data;

    @NotBlank(message = "Il numero di documento del passeggero non è stato inserito.")
    @Size(max = 30, message = "Il numero di documento del passeggero è invalido. (deve essere massimo di 30 caratteri)")
    private String numeroDocumento;

    @NotNull(message = "Il tipo di documento del passeggero non è stato inserito. Inserire 'PASSAPORTO' o 'CARTA_IDENTITA.")
    private TipoDocumento tipoDocumento;

    @NotBlank(message = "Il paese emittente del documento del paseggero non è stato inserito.")
    @Size(max = 2, min = 2, message = "La sigla del paese emittente del documento del passeggero è invalida. La sigla deve essere di 2 caratteri. (es. IT, US, ES, UK)")
    private String paeseEmittente;


    public PasseggeroRequest(String cf, String nome, String cognome, LocalDate data, String numeroDocumento, TipoDocumento tipoDocumento, String paeseEmittente) {
        this.cf = cf;
        this.nome = nome;
        this.cognome = cognome;
        this.data = data;
        this.numeroDocumento = numeroDocumento;
        this.tipoDocumento = tipoDocumento;
        this.paeseEmittente = paeseEmittente;
    }

    public PasseggeroRequest() {
    }

    public String getCf() {
        return cf;
    }

    public void setCf(String cf) {
        this.cf = cf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getPaeseEmittente() {
        return paeseEmittente;
    }

    public void setPaeseEmittente(String paeseEmittente) {
        this.paeseEmittente = paeseEmittente;
    }
    // Devo impedire di avere due passeggeri con lo stesso codice fiscale nella stessa prenotazione.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        // Provo a castare l'oggetto a PasseggeroRequest.
        PasseggeroRequest that = (PasseggeroRequest) o;
        // Ho castato, ma devo vedere se il cf è uguale.
        // Se il cf è null, non posso fare equals, quindi ritorno false.
        // Se entrambi i cf sono null, allora non posso dire che sono uguali, quindi ritorno false.
        return cf != null && that.cf != null
                && cf.equalsIgnoreCase(that.cf);
    }
    // Anche l'hashcode deve essere basato sul codice fiscale.
    @Override
    public int hashCode() {
        // Se cf è null, è 0, altrimenti calcolo l'hash con le lettere maiuscole.
        return cf == null ? 0 : cf.toUpperCase().hashCode();
    }
}
