package it.zthecris.aircompany.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class ClienteRequest {
    @NotBlank(message = "Il codice fiscale del cliente non è stato inserito.")
    @Size(min = 16,max = 16,message = "Il codice fiscale è invalido.")
    private String cf;
    @NotBlank(message = "Il nome del cliente non è stato inseirot.")
    private String nome;
    @NotBlank(message = "Il cognome del cliente non è stato inserito.")
    private String cognome;
    @NotBlank(message = "La data di nascita del cliente non è stata inserita.")
    @Past(message = "La data di nascita è invalida.")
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
