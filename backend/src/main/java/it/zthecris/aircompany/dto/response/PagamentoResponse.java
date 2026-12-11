package it.zthecris.aircompany.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PagamentoResponse {
    private Integer id;
    private BigDecimal importo;
    private String valuta;
    private String metodo;
    private String codiceTransazione;
    private LocalDateTime dataPagamento;
    private PrenotazioneResponse prenotazioneResponse;
    private String statoPagamento;


    public PagamentoResponse(Integer id, BigDecimal importo, String valuta, String metodo, String codiceTransazione, LocalDateTime dataPagamento, PrenotazioneResponse prenotazioneResponse, String statoPagamento) {
        this.id = id;
        this.importo = importo;
        this.valuta = valuta;
        this.metodo = metodo;
        this.codiceTransazione = codiceTransazione;
        this.dataPagamento = dataPagamento;
        this.prenotazioneResponse = prenotazioneResponse;
        this.statoPagamento = statoPagamento;
    }

    public PagamentoResponse() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getImporto() {
        return importo;
    }

    public void setImporto(BigDecimal importo) {
        this.importo = importo;
    }

    public String getValuta() {
        return valuta;
    }

    public void setValuta(String valuta) {
        this.valuta = valuta;
    }

    public String getMetodo() {
        return metodo;
    }

    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }

    public String getCodiceTransazione() {
        return codiceTransazione;
    }

    public void setCodiceTransazione(String codiceTransazione) {
        this.codiceTransazione = codiceTransazione;
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDateTime dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public PrenotazioneResponse getPrenotazioneResponse() {
        return prenotazioneResponse;
    }

    public void setPrenotazioneResponse(PrenotazioneResponse prenotazioneResponse) {
        this.prenotazioneResponse = prenotazioneResponse;
    }

    public String getStatoPagamento() {
        return statoPagamento;
    }

    public void setStatoPagamento(String statoPagamento) {
        this.statoPagamento = statoPagamento;
    }
}
