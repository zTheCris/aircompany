package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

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
    public Aeroporto aeroportoPartenza;
    @ManyToOne
    @JoinColumn(name = "fk_aeroporto_destinazione", nullable = false)
    public Aeroporto aeroportoDestinazione;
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
    @OneToMany(mappedBy = "volo")
    private Set<BigliettoImbarco> bigliettiImbarco = new HashSet<>();
    @OneToMany(mappedBy = "volo")
    private Set<Posto> posti = new HashSet<>();

   
}
