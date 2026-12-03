package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "statibiglietti_imbarco")
public class StatoBigliettoImbarco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nome", nullable = false, unique = true)
    private String nome;
    @OneToMany(mappedBy = "statoBigliettoImbarco")
    public Set<BigliettoImbarco> bigliettiImbarco = new HashSet<>();

    public StatoBigliettoImbarco(Integer id, String nome, Set<BigliettoImbarco> bigliettiImbarco) {
        this.id = id;
        this.nome = nome;
        this.bigliettiImbarco = bigliettiImbarco;
    }

    public StatoBigliettoImbarco() {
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

    public Set<BigliettoImbarco> getBigliettiImbarco() {
        return bigliettiImbarco;
    }

    public void setBigliettiImbarco(Set<BigliettoImbarco> bigliettiImbarco) {
        this.bigliettiImbarco = bigliettiImbarco;
    }

}
