package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "aeroporti")
public class Aeroporto {
    @Id
    @Column(name = "codice_aeroporto")
    // ESEMPIO: FCO
    private String codiceAeroporto;
    @Column(name = "nome",nullable = false)
    // ESEMPIO: Aeroporto di Roma Fiumicino
    private String nome;
    @Column(name = "citta", nullable = false)
    private String citta;
    @Column(name = "piste",nullable = false)
    private Integer piste;

    @OneToMany(mappedBy = "aeroportoPartenza")
    private Set<Volo> voliPartenza = new HashSet<>();
    @OneToMany(mappedBy = "aeroportoDestinazione")
    private Set<Volo> voliDetinazione = new HashSet<>();
    
    public Aeroporto(String codiceAeroporto, String nome, String citta, Integer piste, Set<Volo> voliPartenza, Set<Volo> voliDetinazione) {
        this.codiceAeroporto = codiceAeroporto;
        this.nome = nome;
        this.citta = citta;
        this.piste = piste;
        this.voliPartenza = voliPartenza;
        this.voliDetinazione = voliDetinazione;
    }

    public Aeroporto() {
    }

    public String getCodiceAeroporto() {
        return codiceAeroporto;
    }

    public void setCodiceAeroporto(String codiceAeroporto) {
        this.codiceAeroporto = codiceAeroporto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCitta() {
        return citta;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }

    public Integer getPiste() {
        return piste;
    }

    public void setPiste(Integer piste) {
        this.piste = piste;
    }

    public Set<Volo> getVoliPartenza() {
        return voliPartenza;
    }

    public void setVoliPartenza(Set<Volo> voliPartenza) {
        this.voliPartenza = voliPartenza;
    }

    public Set<Volo> getVoliDetinazione() {
        return voliDetinazione;
    }

    public void setVoliDetinazione(Set<Volo> voliDetinazione) {
        this.voliDetinazione = voliDetinazione;
    }
}
