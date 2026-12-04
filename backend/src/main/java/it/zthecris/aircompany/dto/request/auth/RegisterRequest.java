package it.zthecris.aircompany.dto.request.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class RegisterRequest {

    @NotBlank(message = "Il codice fiscale del cliente non è stato inserito")
    @Size(max = 16, message = "Il codice fiscale è invalido. Riprova.")
    private String cf;
    @NotBlank(message = "Il nome non è stato inserito.")
    private String nome;
    @NotBlank(message = "Il cognome non è stato inserito")
    private String cognome;
    @NotNull(message = "La data non è stata inserita.")
    private LocalDate data;
    @NotBlank(message = "La password non è stata inserita")
    private String password;

    public RegisterRequest() {
    }

    public RegisterRequest(String cf, String nome, String cognome, LocalDate data, String password) {
        this.cf = cf;
        this.nome = nome;
        this.cognome = cognome;
        this.data = data;
        this.password = password;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
