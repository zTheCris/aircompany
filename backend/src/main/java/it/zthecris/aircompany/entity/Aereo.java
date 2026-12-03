package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="aerei")
public class Aereo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "produttore",nullable = false)
    private String produttore;
    @Column(name = "nome", nullable = false)
    private String nome;
    @Column(name = "peso", nullable = false)
    private Long peso;
    @Column(name = "numero_posti",nullable = false)
    private Integer numeroPosti;
    @Column(name = "codice_registrazione",nullable = false, unique = true)
    private String codiceRegistrazione;
    @Column(name = "autonomia", nullable = false)
    private Integer autonomia;

    @OneToMany(mappedBy = "aereo")
    private Set<Volo> voli = new HashSet<>();

    public Aereo() {
    }

    public Aereo(Integer id, String produttore, String nome, Long peso, Integer numeroPosti, String codiceRegistrazione, Integer autonomia, Set<Volo> voli) {
        this.id = id;
        this.produttore = produttore;
        this.nome = nome;
        this.peso = peso;
        this.numeroPosti = numeroPosti;
        this.codiceRegistrazione = codiceRegistrazione;
        this.autonomia = autonomia;
        this.voli = voli;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProduttore() {
        return produttore;
    }

    public void setProduttore(String produttore) {
        this.produttore = produttore;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getPeso() {
        return peso;
    }

    public void setPeso(Long peso) {
        this.peso = peso;
    }

    public Integer getNumeroPosti() {
        return numeroPosti;
    }

    public void setNumeroPosti(Integer numeroPosti) {
        this.numeroPosti = numeroPosti;
    }

    public String getCodiceRegistrazione() {
        return codiceRegistrazione;
    }

    public void setCodiceRegistrazione(String codiceRegistrazione) {
        this.codiceRegistrazione = codiceRegistrazione;
    }

    public Integer getAutonomia() {
        return autonomia;
    }

    public void setAutonomia(Integer autonomia) {
        this.autonomia = autonomia;
    }

    public Set<Volo> getVoli() {
        return voli;
    }

    public void setVoli(Set<Volo> voli) {
        this.voli = voli;
    }
}
