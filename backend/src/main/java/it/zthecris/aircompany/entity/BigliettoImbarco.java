package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "biglietti_imbarco")
public class BigliettoImbarco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "fk_prenotazione",nullable = false)
    private Prenotazione prenotazione;
    @ManyToOne
    @JoinColumn(name = "fk_volo", nullable = false)
    private Volo volo;
    @Column(name = "numero_biglietto", nullable = false , unique = true)
    private String numeroBiglietto;
    @ManyToOne
    @JoinColumn(name = "fk_cf", nullable = false)
    private Cliente cliente;
    @ManyToOne
    @JoinColumn(name = "fk_stato", nullable = false)
    private StatoBigliettoImbarco statoBigliettoImbarco;

    @OneToMany(mappedBy = "bigliettoImbarco")
    private Set<Bagaglio> bagagli= new HashSet<>();
    @OneToMany(mappedBy = "bigliettoImbarco")
    private Set<Posto> posti = new HashSet<>();

    public BigliettoImbarco(Integer id, Prenotazione prenotazione, Volo volo, String numeroBiglietto, Cliente cliente, StatoBigliettoImbarco statoBigliettoImbarco, Set<Bagaglio> bagagli, Set<Posto> posti) {
        this.id = id;
        this.prenotazione = prenotazione;
        this.volo = volo;
        this.numeroBiglietto = numeroBiglietto;
        this.cliente = cliente;
        this.statoBigliettoImbarco = statoBigliettoImbarco;
        this.bagagli = bagagli;
        this.posti = posti;
    }

    public BigliettoImbarco() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Prenotazione getPrenotazione() {
        return prenotazione;
    }

    public void setPrenotazione(Prenotazione prenotazione) {
        this.prenotazione = prenotazione;
    }

    public Volo getVolo() {
        return volo;
    }

    public void setVolo(Volo volo) {
        this.volo = volo;
    }

    public String getNumeroBiglietto() {
        return numeroBiglietto;
    }

    public void setNumeroBiglietto(String numeroBiglietto) {
        this.numeroBiglietto = numeroBiglietto;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public StatoBigliettoImbarco getStatoBigliettoImbarco() {
        return statoBigliettoImbarco;
    }

    public void setStatoBigliettoImbarco(StatoBigliettoImbarco statoBigliettoImbarco) {
        this.statoBigliettoImbarco = statoBigliettoImbarco;
    }

    public Set<Bagaglio> getBagagli() {
        return bagagli;
    }

    public void setBagagli(Set<Bagaglio> bagagli) {
        this.bagagli = bagagli;
    }

    public Set<Posto> getPosti() {
        return posti;
    }

    public void setPosti(Set<Posto> posti) {
        this.posti = posti;
    }
}
