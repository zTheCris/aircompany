package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name ="prenotazioni" )
public class Prenotazione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "data_prenotazione",nullable = false)
    private LocalDateTime dataPrenotazione;

    @ManyToOne
    @JoinColumn(name = "fk_stato",nullable = false)
    private StatoPrenotazione statoPrenotazione;
    // Il cliente autenticato che ha effettuato la prenotazione.
    @ManyToOne
    @JoinColumn(name = "fk_cliente_creatore", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "fk_volo", nullable = false)
    private Volo volo;
    // Dopo che ho creato la classe PrenotazioneCliente, posso definire la relazione tra prenotazioni e clienti. La relazione è molti a molti, quindi devo usare una Set di PrenotazioneCliente.

    @OneToMany(mappedBy = "prenotazione")
    private Set<Pagamento> pagamenti = new HashSet<>();
    // La PERSIST mi serve perchè quando creo una prenotazione è probabile che devo anche creare nuovi passeggeri! Hibernate in automatico quando farà la save salverà anche i nuovi passeggeri.
    @OneToMany(mappedBy = "prenotazione", cascade = CascadeType.PERSIST)
    private Set<Passeggero> passeggeri = new HashSet<>();

    public Prenotazione(Integer id, LocalDateTime dataPrenotazione, StatoPrenotazione statoPrenotazione, Cliente cliente, Volo volo, Set<Pagamento> pagamenti, Set<Passeggero> passeggeri) {
        this.id = id;
        this.dataPrenotazione = dataPrenotazione;
        this.statoPrenotazione = statoPrenotazione;
        this.cliente = cliente;
        this.volo = volo;
        this.pagamenti = pagamenti;
        this.passeggeri = passeggeri;
    }

    public Prenotazione() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getDataPrenotazione() {
        return dataPrenotazione;
    }

    public void setDataPrenotazione(LocalDateTime dataPrenotazione) {
        this.dataPrenotazione = dataPrenotazione;
    }

    public StatoPrenotazione getStatoPrenotazione() {
        return statoPrenotazione;
    }

    public void setStatoPrenotazione(StatoPrenotazione statoPrenotazione) {
        this.statoPrenotazione = statoPrenotazione;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Volo getVolo() {
        return volo;
    }

    public void setVolo(Volo volo) {
        this.volo = volo;
    }

    public Set<Pagamento> getPagamenti() {
        return pagamenti;
    }

    public void setPagamenti(Set<Pagamento> pagamenti) {
        this.pagamenti = pagamenti;
    }

    public Set<Passeggero> getPasseggeri() {
        return passeggeri;
    }

    public void setPasseggeri(Set<Passeggero> passeggeri) {
        this.passeggeri = passeggeri;
    }
}