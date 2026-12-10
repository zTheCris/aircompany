package it.zthecris.aircompany.dto.response;

import it.zthecris.aircompany.enums.TipoDocumento;

import java.time.LocalDate;

public class PasseggeroResponse {
    private Integer id;
    private String cf;
    private String nome;
    private String cognome;
    private LocalDate data;
    private TipoDocumento tipoDocumento;
    private String paeseEmittente;
    private String numeroDocumento;


    public PasseggeroResponse(Integer id, String cf, String nome, String cognome, LocalDate data, TipoDocumento tipoDocumento, String paeseEmittente, String numeroDocumento) {
        this.id = id;
        this.cf = cf;
        this.nome = nome;
        this.cognome = cognome;
        this.data = data;
        this.tipoDocumento = tipoDocumento;
        this.paeseEmittente = paeseEmittente;
        this.numeroDocumento = numeroDocumento;
    }

    public PasseggeroResponse() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getPaeseEmittente() {
        return paeseEmittente;
    }

    public void setPaeseEmittente(String paeseEmittente) {
        this.paeseEmittente = paeseEmittente;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }
}
