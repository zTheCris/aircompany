package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "statipagamenti")
public class StatoPagamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nome", nullable = false, unique = true)
    private String nome;
    @OneToMany(mappedBy = "statoPagamento", cascade = CascadeType.PERSIST)
    private Set<Pagamento> pagamenti = new HashSet<>();

    public StatoPagamento() {
    }

    public StatoPagamento(Integer id, String nome, Set<Pagamento> pagamenti) {
        this.id = id;
        this.nome = nome;
        this.pagamenti = pagamenti;
    }

    public StatoPagamento(String nome) {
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

    public Set<Pagamento> getPagamenti() {
        return pagamenti;
    }

    public void setPagamenti(Set<Pagamento> pagamenti) {
        this.pagamenti = pagamenti;
    }
}
