package it.zthecris.aircompany.dto.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AeroportoResponse {
    @NotBlank(message = "Il codice dell'aeroporto non è stato inserito.")
    @Size(max = 3, message = "Il codice dell'aeroporto non può superare i 3 caratteri.")
    private String codiceAeroporto;

    @NotBlank(message = "Il nome dell'aeroporto non è stato inserito.")
    private String nome;

    @NotBlank(message = "La città dell'aeroporto non è stata inserita.")
    private String citta;
    @NotNull(message = "Il numero di piste dell'aeroporto non è stato inserito.")
    private Integer piste;

    public AeroportoResponse(String codiceAeroporto, String nome, String citta, Integer piste) {
        this.codiceAeroporto = codiceAeroporto;
        this.nome = nome;
        this.citta = citta;
        this.piste = piste;
    }

    public String getCodiceAeroporto() {
        return codiceAeroporto;
    }

    public void setCodiceAeroporto(String codiceAeroporto) {
        this.codiceAeroporto = codiceAeroporto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCitta() {
        return citta;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }

    public Integer getPiste() {
        return piste;
    }

    public void setPiste(Integer piste) {
        this.piste = piste;
    }

    public AeroportoResponse() {
    }
}
