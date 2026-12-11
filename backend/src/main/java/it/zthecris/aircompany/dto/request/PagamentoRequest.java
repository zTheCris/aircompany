package it.zthecris.aircompany.dto.request;

import jakarta.validation.constraints.NotBlank;

public class PagamentoRequest {
    // Il client dice solamente il tipo di metodo utilizzato.
    @NotBlank(message = "Il metodo di pagamento non è stato indicato.")
    private String metodo;

    public PagamentoRequest(String metodo) {
        this.metodo = metodo;
    }

    public String getMetodo() {
        return metodo;
    }

    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }
}
