package it.zthecris.aircompany.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "stati_voli")
public class StatoVolo {
    @Id
    private Integer id;
    @Column(name = "nome", nullable = false, unique = true)
    private String nome;

    public StatoVolo() {
    }

    public StatoVolo(Integer id, String nome) {
        this.id = id;
        this.nome = nome;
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
}
