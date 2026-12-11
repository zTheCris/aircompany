package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "voli")
public class Volo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "numero_volo", nullable = false)
    private String numeroVolo;

    @ManyToOne
    @JoinColumn(name = "fk_aeroporto_partenza", nullable = false)
    private Aeroporto aeroportoPartenza;
    @ManyToOne
    @JoinColumn(name = "fk_aeroporto_destinazione", nullable = false)
    private Aeroporto aeroportoDestinazione;
    @ManyToOne
    @JoinColumn(name = "fk_stato", nullable = false)
    private StatoVolo stato;
    @ManyToOne
    @JoinColumn(name = "fk_aereo",nullable = false)
    private Aereo aereo;
    @Column(name = "orario_partenza", nullable = false)
    private LocalDateTime orarioPartenza;
    @Column(name = "orario_arrivo", nullable = false)
    private LocalDateTime orarioArrivo;
    @Column(name = "prezzo_base", nullable = false)
    private BigDecimal prezzoBase;
    @Column(name = "valuta", nullable = false)
    private String valuta;

    @OneToMany(mappedBy = "volo")
    private Set<BigliettoImbarco> bigliettiImbarco = new HashSet<>();
    @OneToMany(mappedBy = "volo")
    private Set<Posto> posti = new HashSet<>();
    @OneToMany(mappedBy = "volo")
    private Set<Prenotazione> prenotazioni = new HashSet<>();

    public Volo(Integer id, String numeroVolo, Aeroporto aeroportoPartenza, Aeroporto aeroportoDestinazione, StatoVolo stato, Aereo aereo, LocalDateTime orarioPartenza, LocalDateTime orarioArrivo, BigDecimal prezzoBase, String valuta, Set<BigliettoImbarco> bigliettiImbarco, Set<Posto> posti, Set<Prenotazione> prenotazioni) {
        this.id = id;
        this.numeroVolo = numeroVolo;
        this.aeroportoPartenza = aeroportoPartenza;
        this.aeroportoDestinazione = aeroportoDestinazione;
        this.stato = stato;
        this.aereo = aereo;
        this.orarioPartenza = orarioPartenza;
        this.orarioArrivo = orarioArrivo;
        this.prezzoBase = prezzoBase;
        this.valuta = valuta;
        this.bigliettiImbarco = bigliettiImbarco;
        this.posti = posti;
        this.prenotazioni = prenotazioni;
    }

    public Volo() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumeroVolo() {
        return numeroVolo;
    }

    public void setNumeroVolo(String numeroVolo) {
        this.numeroVolo = numeroVolo;
    }

    public Aeroporto getAeroportoPartenza() {
        return aeroportoPartenza;
    }

    public void setAeroportoPartenza(Aeroporto aeroportoPartenza) {
        this.aeroportoPartenza = aeroportoPartenza;
    }

    public Aeroporto getAeroportoDestinazione() {
        return aeroportoDestinazione;
    }

    public void setAeroportoDestinazione(Aeroporto aeroportoDestinazione) {
        this.aeroportoDestinazione = aeroportoDestinazione;
    }

    public StatoVolo getStato() {
        return stato;
    }

    public void setStato(StatoVolo stato) {
        this.stato = stato;
    }

    public Aereo getAereo() {
        return aereo;
    }

    public void setAereo(Aereo aereo) {
        this.aereo = aereo;
    }

    public LocalDateTime getOrarioPartenza() {
        return orarioPartenza;
    }

    public void setOrarioPartenza(LocalDateTime orarioPartenza) {
        this.orarioPartenza = orarioPartenza;
    }

    public LocalDateTime getOrarioArrivo() {
        return orarioArrivo;
    }

    public void setOrarioArrivo(LocalDateTime orarioArrivo) {
        this.orarioArrivo = orarioArrivo;
    }

    public BigDecimal getPrezzoBase() {
        return prezzoBase;
    }

    public void setPrezzoBase(BigDecimal prezzoBase) {
        this.prezzoBase = prezzoBase;
    }

    public String getValuta() {
        return valuta;
    }

    public void setValuta(String valuta) {
        this.valuta = valuta;
    }

    public Set<BigliettoImbarco> getBigliettiImbarco() {
        return bigliettiImbarco;
    }

    public void setBigliettiImbarco(Set<BigliettoImbarco> bigliettiImbarco) {
        this.bigliettiImbarco = bigliettiImbarco;
    }

    public Set<Posto> getPosti() {
        return posti;
    }

    public void setPosti(Set<Posto> posti) {
        this.posti = posti;
    }

    public Set<Prenotazione> getPrenotazioni() {
        return prenotazioni;
    }

    public void setPrenotazioni(Set<Prenotazione> prenotazioni) {
        this.prenotazioni = prenotazioni;
    }
}
