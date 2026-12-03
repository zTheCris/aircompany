package it.zthecris.aircompany.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class AereoRequest {
    @NotBlank(message = "Il produttore dell'aereomobile non è stato inserito")
    private String produttore;
    @NotBlank(message = "Il nome dell'aereomobile non è stato inserito.")
    private String nome;
    @NotNull(message = "Il peso dell'aereomobile non è stato inserito.")
    private Long peso;
    @NotNull(message = "Il numero di posti dell'aereomobile non è stato inserito.")
    private Integer numeroPosti;
    @NotBlank(message = "Il codice di registrazione dell'aereomobile non è stato inserito.")
    @Size(max = 3, message = "Il codice di registrazione inserito è più grande di 3 cifre.")
    private String codiceRegistrazione;
    @NotBlank(message = "L'autonomia dell'aereomobile non è stata inserita.")
    @PositiveOrZero(message = "L'autonomia dell'aeromobile inserita è minore di 0. Riprovare.")
    private Integer autonomia;

    public AereoRequest(String produttore, String nome, Long peso, Integer numeroPosti, String codiceRegistrazione, Integer autonomia) {
        this.produttore = produttore;
        this.nome = nome;
        this.peso = peso;
        this.numeroPosti = numeroPosti;
        this.codiceRegistrazione = codiceRegistrazione;
        this.autonomia = autonomia;
    }

    public AereoRequest() {
    }

    public String getProduttore() {
        return produttore;
    }

    public void setProduttore(String produttore) {
        this.produttore = produttore;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getPeso() {
        return peso;
    }

    public void setPeso(Long peso) {
        this.peso = peso;
    }

    public Integer getNumeroPosti() {
        return numeroPosti;
    }

    public void setNumeroPosti(Integer numeroPosti) {
        this.numeroPosti = numeroPosti;
    }

    public String getCodiceRegistrazione() {
        return codiceRegistrazione;
    }

    public void setCodiceRegistrazione(String codiceRegistrazione) {
        this.codiceRegistrazione = codiceRegistrazione;
    }

    public Integer getAutonomia() {
        return autonomia;
    }

    public void setAutonomia(Integer autonomia) {
        this.autonomia = autonomia;
    }
}
