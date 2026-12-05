package it.zthecris.aircompany.entity.ids;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;

/**
 * La classe {@code PrenotazioneClienteId} rappresenta una chiave primaria composta per l'entità PrenotazioneCliente. <br>
 * Questa classe è importante per rappresentare la relazione molti-a-molti tra le entità {@code Prenotazione} e {@code Cliente}, dove ogni prenotazione può essere associata a più clienti e viceversa. <br>
 * Senza questa classe, nel Service sarebbe stato necessario ogni volta interrogare il database per ottenere l'id della prenotazione e il codice fiscale del cliente, rendendo il codice più complesso e meno leggibile. <br>
 * Implementando questa classe, possiamo rappresentare in modo chiaro e conciso la chiave primaria composta, semplificando la gestione delle relazioni tra le entità {@code Prenotazione} e {@code Cliente}. <br>
 */
// L'annotazione Embeddable indica che questa classe può essere incorporata in un'altra entità come parte della sua chiave primaria.
// In questo caso, la classe PrenotazioneClienteId rappresenta una chiave primaria composta per l'entità PrenotazioneCliente.
@Embeddable
public class PrenotazioneClienteId implements Serializable {
    @Column(name = "fk_prenotazione")
    private Integer prenotazioneId;
    @Column(name = "fk_cf")
    private String clienteCf;

    public PrenotazioneClienteId(Integer prenotazioneId, String clienteCf) {
        this.prenotazioneId = prenotazioneId;
        this.clienteCf = clienteCf;
    }

    public PrenotazioneClienteId() {
    }

    public Integer getPrenotazioneId() {
        return prenotazioneId;
    }

    public void setPrenotazioneId(Integer prenotazioneId) {
        this.prenotazioneId = prenotazioneId;
    }

    public String getClienteCf() {
        return clienteCf;
    }

    public void setClienteCf(String clienteCf) {
        this.clienteCf = clienteCf;
    }
    // Nelle classi Serializable, è buona pratica implementare i metodi equals() e hashCode() per garantire che due oggetti siano considerati uguali se hanno gli stessi valori di chiave primaria.
    @Override
    public boolean equals(Object o){
        // Devo confrontare la chiave primaria composta di due oggetti PrenotazioneClienteId per determinare se sono uguali.
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PrenotazioneClienteId that = (PrenotazioneClienteId) o;
        // Dato che l'oggetto potrebbe non essere inizializzato, non posso richiamare direttamente equals(), perché potrebbe generare un NullPointerException. Quindi, prima di richiamare equals(), devo verificare se le proprietà prenotazioneId e clienteCf sono diverse da null.
        if (prenotazioneId == null || that.prenotazioneId == null)
            return false;
        if (clienteCf == null || that.clienteCf == null)
            return false;
        // Se entrambe le proprietà sono diverse da null, posso richiamare equals() per confrontare i valori delle proprietà prenotazioneId e clienteCf dei due oggetti PrenotazioneClienteId.
        return prenotazioneId.equals(that.prenotazioneId) && clienteCf.equals(that.clienteCf);
        // In alternativa, potremmo usare il metodo statico Objects.equals() che gestisce automaticamente i valori null. (avrei evitato gli if precedenti)
    }

    /**
     * Calcola l'hash code dell'oggetto {@code PrenotazioneClienteId} basandosi sui valori delle proprietà {@code prenotazioneId}  e {@code clienteCf}. <br>
     * Questo metodo è importante per garantire che due oggetti {@code PrenotazioneClienteId} con gli stessi valori di chiave primaria abbiano lo stesso hash code,
     * il che è essenziale per il corretto funzionamento delle strutture dati basate su hash, come {@code HashMap} e {@code HashSet} <br>
     * Il calcolo dell'hash è il seguente: 31 * prenotazioneId.hashCode() + clienteCf.hashCode() <br>
     * - 31 sarebbe un numero primo scelto per ridurre le collisioni di hash.<br>
     * - prenotazioneId.hashCode() calcola l'hash code della proprietà prenotazioneId.<br>
     * - clienteCf.hashCode() calcola l'hash code della proprietà clienteCf.<br>
     * - La somma dei due hash code viene moltiplicata per 31 per ottenere un hash code finale che rappresenta l'oggetto PrenotazioneClienteId<br>
     * @return l'hash code calcolato dell'oggetto PrenotazioneClienteId
     */
    // Per generare un hash code coerente con il metodo equals(), utilizzo i valori delle proprietà prenotazioneId e clienteCf per calcolare l'hash code dell'oggetto PrenotazioneClienteId.
    @Override
    public int hashCode() {
        // Faccio lo stesso dell'equals, controllo se sono null e se lo sono ritorno 0, altrimenti calcolo l'hash code.
        if (prenotazioneId == null || clienteCf == null)
            return 0;
        // Calcolo l'hash code combinando i valori delle proprietà prenotazioneId e clienteCf.
        return 31 * prenotazioneId.hashCode() + clienteCf.hashCode();
    }


}
