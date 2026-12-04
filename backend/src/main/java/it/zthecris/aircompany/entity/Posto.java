package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "posti")
public class Posto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumns({
            @JoinColumn(
                    name = "fk_bigliettoimbarco",
                    nullable = false,
                    referencedColumnName = "id"
            ),
            @JoinColumn(
                    name = "fk_volo",
                    referencedColumnName = "fk_volo",
                    nullable = false
            )
    })
    private BigliettoImbarco bigliettoImbarco;

    @ManyToOne
    @JoinColumn(name = "fk_volo", insertable = false, updatable = false)
    private Volo volo;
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
    /**
     * Imposta il volo associato al posto in SOLA LETTURA.
     * La colonna fk_volo viene gestita dalla relazione composta con BigliettoImbarco,
     * quindi questa relazione non può modificare il volo nel database.
     *
     * @param volo volo associato al posto
     */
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
