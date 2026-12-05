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

    // Dopo che ho creato la classe PrenotazioneCliente, posso definire la relazione tra prenotazioni e clienti. La relazione è molti a molti, quindi devo usare una Set di PrenotazioneCliente.
    @OneToMany(mappedBy = "prenotazione")
    private Set<PrenotazioneCliente> prenotazioniClienti = new HashSet<>();
    @OneToMany(mappedBy = "prenotazione")
    private Set<Pagamento> pagamenti = new HashSet<>();

    public Prenotazione(Integer id, LocalDateTime dataPrenotazione, StatoPrenotazione statoPrenotazione, Set<PrenotazioneCliente> prenotazioniClienti, Set<Pagamento> pagamenti) {
        this.id = id;
        this.dataPrenotazione = dataPrenotazione;
        this.statoPrenotazione = statoPrenotazione;
        this.prenotazioniClienti = prenotazioniClienti;
        this.pagamenti = pagamenti;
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

    public Set<PrenotazioneCliente> getPrenotazioniClienti() {
        return prenotazioniClienti;
    }

    public void setPrenotazioniClienti(Set<PrenotazioneCliente> prenotazioniClienti) {
        this.prenotazioniClienti = prenotazioniClienti;
    }

    public Set<Pagamento> getPagamenti() {
        return pagamenti;
    }

    public void setPagamenti(Set<Pagamento> pagamenti) {
        this.pagamenti = pagamenti;
    }
}