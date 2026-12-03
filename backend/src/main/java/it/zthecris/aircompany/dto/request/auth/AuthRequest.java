package it.zthecris.aircompany.dto.request.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AuthRequest {
    @NotBlank(message = "Il codice fiscale non può essere vuoto.")
    @Size(max = 16,message = "Il codice fiscale inserito non è valido. Riprova.")
    private String cf;
    @NotBlank(message = "La password non può essere vuota.")
    private String password;

    public AuthRequest(String cf, String password) {
        this.cf = cf;
        this.password = password;
    }

    public AuthRequest() {
    }

    public String getCf() {
        return cf;
    }

    public void setCf(String cf) {
        this.cf = cf;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
