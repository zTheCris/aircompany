package it.zthecris.aircompany.entity;

import it.zthecris.aircompany.enums.TipoDocumento;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "passeggeri")

public class Passeggero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "cf", nullable = false, length = 16)
    private String cf;
    @Column(name = "nome", nullable = false, length = 255)
    private String nome;
    @Column(name = "cognome", nullable = false, length = 255)
    private String cognome;
    @Column(name = "data", nullable = false)
    private LocalDate data;
    @ManyToOne
    @JoinColumn(name = "fk_prenotazione", nullable = false)
    private Prenotazione prenotazione;
    // ESEMPIO: CARTA IDENTITA, O PASSAPORTO.
    @Column(name = "tipo_documento", length = 20)
    @Enumerated(EnumType.STRING)
    private TipoDocumento tipoDocumento;

    @Column(name = "paese_emittente", length = 2)
    // ES: US,IT,ES,...
    private String paeseEmittente;
    @Column(name = "numero_documento", length = 30)
    private String numeroDocumento;


    public Passeggero(Integer id, String cf, String nome, String cognome, LocalDate data, Prenotazione prenotazione, TipoDocumento tipoDocumento, String paeseEmittente, String numeroDocumento) {
        this.id = id;
        this.cf = cf;
        this.nome = nome;
        this.cognome = cognome;
        this.data = data;
        this.prenotazione = prenotazione;
        this.tipoDocumento = tipoDocumento;
        this.paeseEmittente = paeseEmittente;
        this.numeroDocumento = numeroDocumento;
    }


    public Passeggero() {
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

    public Prenotazione getPrenotazione() {
        return prenotazione;
    }

    public void setPrenotazione(Prenotazione prenotazione) {
        this.prenotazione = prenotazione;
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
