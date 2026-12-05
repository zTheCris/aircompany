package it.zthecris.aircompany.dto.request;

import java.time.LocalDate;

public class ClienteRequest {
    private String cf;
    private String nome;
    private String cognome;
    private LocalDate data;

    public ClienteRequest(String cf, String nome, String cognome, LocalDate data) {
        this.cf = cf;
        this.nome = nome;
        this.cognome = cognome;
        this.data = data;
    }

    public ClienteRequest() {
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
}
