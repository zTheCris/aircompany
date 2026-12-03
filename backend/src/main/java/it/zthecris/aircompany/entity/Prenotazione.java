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

    @ManyToMany
    @JoinTable(
            name = "prenotazioni_clienti",
            joinColumns = @JoinColumn(name = "fk_prenotazione",nullable = false),
            inverseJoinColumns = @JoinColumn(name = "fk_cf",nullable = false)
    )
    private Set<Cliente> clienti = new HashSet<>();

    @OneToMany(mappedBy = "prenotazione")
    private Set<Pagamento> pagamenti;

    public Prenotazione(Integer id, LocalDateTime dataPrenotazione, StatoPrenotazione statoPrenotazione, Set<Cliente> clienti, Set<Pagamento> pagamenti) {
        this.id = id;
        this.dataPrenotazione = dataPrenotazione;
        this.statoPrenotazione = statoPrenotazione;
        this.clienti = clienti;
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

    public Set<Cliente> getClienti() {
        return clienti;
    }

    public void setClienti(Set<Cliente> clienti) {
        this.clienti = clienti;
    }

    public Set<Pagamento> getPagamenti() {
        return pagamenti;
    }

    public void setPagamenti(Set<Pagamento> pagamenti) {
        this.pagamenti = pagamenti;
    }
}