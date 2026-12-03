package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "statiprenotazioni")
public class StatoPrenotazione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nome",nullable = false,unique = true)
    private String nome;

    @OneToMany(mappedBy = "statoPrenotazione")
    private Set<Prenotazione> prenotazioni = new HashSet<>();

    public StatoPrenotazione(Integer id, String nome, Set<Prenotazione> prenotazioni) {
        this.id = id;
        this.nome = nome;
        this.prenotazioni = prenotazioni;
    }

    public StatoPrenotazione() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Set<Prenotazione> getPrenotazioni() {
        return prenotazioni;
    }

    public void setPrenotazioni(Set<Prenotazione> prenotazioni) {
        this.prenotazioni = prenotazioni;
    }
}
