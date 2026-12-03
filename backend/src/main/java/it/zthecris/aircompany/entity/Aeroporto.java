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


}
