package it.zthecris.aircompany.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "clienti")
public class Cliente {
    @Id
    private String cf;
    @Column(name = "nome", nullable = false)
    private String nome;
    @Column(name = "cognome", nullable = false)
    private String cognome;
    @Column(name = "data", nullable = false)
    private LocalDate data;
    @Column(name = "password", nullable = false)
    private String password;
    // Lo stesso di Prenotazione, ma dal verso opposto.
    @OneToMany(mappedBy = "cliente")
    private Set<PrenotazioneCliente> prenotazioniClienti = new HashSet<>();

    public Cliente(String cf, String nome, String cognome, LocalDate data, String password, Set<PrenotazioneCliente> prenotazioniClienti) {
        this.cf = cf;
        this.nome = nome;
        this.cognome = cognome;
        this.data = data;
        this.password = password;
        this.prenotazioniClienti = prenotazioniClienti;
    }

    public Cliente(String cf, String nome, String cognome, LocalDate data) {
        this.cf = cf;
        this.nome = nome;
        this.cognome = cognome;
        this.data = data;
    }

    public Cliente() {
    }

    public String getCf() {
        return cf;
    }

    public void setCf(String cf) {
        this.cf = cf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<PrenotazioneCliente> getPrenotazioniClienti() {
        return prenotazioniClienti;
    }

    public void setPrenotazioniClienti(Set<PrenotazioneCliente> prenotazioniClienti) {
        this.prenotazioniClienti = prenotazioniClienti;
    }
}
