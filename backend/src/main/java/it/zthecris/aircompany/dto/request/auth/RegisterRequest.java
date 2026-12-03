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
}
