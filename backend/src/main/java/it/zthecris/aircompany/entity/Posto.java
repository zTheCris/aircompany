package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "posti")
public class Posto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "fk_bigliettoimbarco", nullable = false)
    private BigliettoImbarco bigliettoImbarco;
    @ManyToOne
    @JoinColumn(name = "fk_volo", nullable = false)
    private Volo volo;
    @Column(name = "posto", nullable = false)
    private String posto;

    public Posto(Integer id, BigliettoImbarco bigliettoImbarco, Volo volo, String posto) {
        this.id = id;
        this.bigliettoImbarco = bigliettoImbarco;
        this.volo = volo;
        this.posto = posto;
    }

    public Posto() {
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

    public Volo getVolo() {
        return volo;
    }

    public void setVolo(Volo volo) {
        this.volo = volo;
    }

    public String getPosto() {
        return posto;
    }

    public void setPosto(String posto) {
        this.posto = posto;
    }
}
