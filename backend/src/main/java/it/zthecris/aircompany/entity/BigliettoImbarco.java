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
    @JoinColumn(name = "fk_volo", nullable = false)
    private Volo volo;
    @Column(name = "numero_biglietto", nullable = false , unique = true)
    private String numeroBiglietto;

    // Adesso, rispetto ad avere due chiavi esterne, una per la prenotazione e una per il cliente, faccio utilizzo della classe PrenotazioneCliente che mi raggrupppa
    // entrambe le informazioni direttamente in una variabile, cosi da separare il ruolo della JOIN Table direttamente alla classe.

    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "fk_prenotazione", referencedColumnName = "fk_prenotazione", nullable = false),
            @JoinColumn(name = "fk_cf", referencedColumnName = "fk_cf", nullable = false)
    })
    private PrenotazioneCliente prenotazioneCliente;

    @ManyToOne
    @JoinColumn(name = "fk_stato", nullable = false)
    private StatoBigliettoImbarco statoBigliettoImbarco;

    @OneToMany(mappedBy = "bigliettoImbarco")
    private Set<Bagaglio> bagagli= new HashSet<>();
    @OneToMany(mappedBy = "bigliettoImbarco")
    private Set<Posto> posti = new HashSet<>();

    public BigliettoImbarco(Integer id, Volo volo, String numeroBiglietto, PrenotazioneCliente prenotazioneCliente, StatoBigliettoImbarco statoBigliettoImbarco, Set<Bagaglio> bagagli, Set<Posto> posti) {
        this.id = id;
        this.volo = volo;
        this.numeroBiglietto = numeroBiglietto;
        this.prenotazioneCliente = prenotazioneCliente;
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

    public PrenotazioneCliente getPrenotazioneCliente() {
        return prenotazioneCliente;
    }

    public void setPrenotazioneCliente(PrenotazioneCliente prenotazioneCliente) {
        this.prenotazioneCliente = prenotazioneCliente;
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
