package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagamenti")
public class Pagamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "importo", nullable = false)
    private BigDecimal importo;
    @Column(name = "valuta", nullable = false, length = 3)
    private String valuta;
    @Column(name = "metodo")
    // ESEMPIO: CARTA DI CREDITO
    private String metodo;
    @Column(name = "codice_transazione",unique = true)
    private String codiceTransazione;
    @Column(name = "data_pagamento")
    private LocalDateTime dataPagamento;

   @ManyToOne
   @JoinColumn(name = "fk_stato", nullable = false)
   private StatoPagamento statoPagamento;
   @ManyToOne
   @JoinColumn(name = "fk_prenotazione", nullable = false)
   private Prenotazione prenotazione;

    public Pagamento(Integer id, BigDecimal importo, String valuta, String metodo, String codiceTransazione, LocalDateTime dataPagamento, StatoPagamento statoPagamento, Prenotazione prenotazione) {
        this.id = id;
        this.importo = importo;
        this.valuta = valuta;
        this.metodo = metodo;
        this.codiceTransazione = codiceTransazione;
        this.dataPagamento = dataPagamento;
        this.statoPagamento = statoPagamento;
        this.prenotazione = prenotazione;
    }

    public Pagamento() {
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

    public StatoPagamento getStatoPagamento() {
        return statoPagamento;
    }

    public void setStatoPagamento(StatoPagamento statoPagamento) {
        this.statoPagamento = statoPagamento;
    }

    public Prenotazione getPrenotazione() {
        return prenotazione;
    }

    public void setPrenotazione(Prenotazione prenotazione) {
        this.prenotazione = prenotazione;
    }
}
