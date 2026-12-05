package it.zthecris.aircompany.entity;

import it.zthecris.aircompany.entity.ids.PrenotazioneClienteId;
import jakarta.persistence.*;

/**
 * Lo scopo di questa classe è quello di rappresentare la relazione tra le prenotazioni e i clienti.<br>
 * La classe fa da ponte tra le entità Prenotazione e Cliente, permettendo di associare più clienti a una prenotazione e viceversa.<br>
 * La comodità rispetto alla @ManyToMany è che posso aggiungere ulteriori attributi alla relazione, e posso usare una chiave primaria composta per rappresentare la relazione in modo più chiaro e conciso.<br>
 * Senza questa classe, nel Service sarebbe stato necessario ogni volta interrogare il database per ottenere l'id della prenotazione e il codice fiscale del cliente, rendendo il codice più complesso e meno leggibile.<br>
 */
@Entity
@Table(name = "prenotazioni_clienti")
public class PrenotazioneCliente {
    // L'id è una chiave composta poichè la relazione è molti a molti tra prenotazioni e clienti. Quindi dovrò usare un EmbeddedId.
    @EmbeddedId
    private PrenotazioneClienteId id;
    // Ora vanno definite le rlelazioni da entrambi i lati. Quindi da prenotazione verso cliente e da cliente verso prenotazione.
    @ManyToOne(fetch = FetchType.LAZY) // LAZY significa che quando qualcuno chiede una prenotazione, non carica automaticamente i clienti associati. Carica solo quando si accede esplicitamente ai clienti.
    // MapsId indica la mappatura della FK alla chiave primaria della tabella PrenotazioneCliente, che fa riferimento a Prenotazioni.
    @MapsId("prenotazioneId")
    @JoinColumn(name = "fk_prenotazione", nullable = false)
    private Prenotazione prenotazione;
    // Stesso di sopra, ma per Cliente.
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("clienteCf")
    @JoinColumn(name = "fk_cf", nullable = false)
    private Cliente cliente;

    public PrenotazioneCliente(PrenotazioneClienteId id, Prenotazione prenotazione, Cliente cliente) {
        this.id = id;
        this.prenotazione = prenotazione;
        this.cliente = cliente;
    }

    public PrenotazioneCliente() {
    }

    public PrenotazioneClienteId getId() {
        return id;
    }

    public void setId(PrenotazioneClienteId id) {
        this.id = id;
    }

    public Prenotazione getPrenotazione() {
        return prenotazione;
    }

    public void setPrenotazione(Prenotazione prenotazione) {
        this.prenotazione = prenotazione;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
