package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bagagli")
public class Bagaglio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "fk_bigliettoimbarco", nullable = false)
    private BigliettoImbarco bigliettoImbarco;
    @Column(name = "peso_bagaglio")
    private Integer pesoBagaglio;

    public Bagaglio(Integer id, BigliettoImbarco bigliettoImbarco, Integer pesoBagaglio) {
        this.id = id;
        this.bigliettoImbarco = bigliettoImbarco;
        this.pesoBagaglio = pesoBagaglio;
    }

    public Bagaglio() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigliettoImbarco getBigliettoImbarco() {
        return bigliettoImbarco;
    }

    public void setBigliettoImbarco(BigliettoImbarco bigliettoImbarco) {
        this.bigliettoImbarco = bigliettoImbarco;
    }

    public Integer getPesoBagaglio() {
        return pesoBagaglio;
    }

    public void setPesoBagaglio(Integer pesoBagaglio) {
        this.pesoBagaglio = pesoBagaglio;
    }
}
