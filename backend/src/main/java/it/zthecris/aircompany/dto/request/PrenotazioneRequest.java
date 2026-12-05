package it.zthecris.aircompany.dto.request;

import java.util.List;

public class PrenotazioneRequest {
    private List<String> codiciFiscaliPasseggeri;

    public PrenotazioneRequest(List<String> codiciFiscaliPasseggeri) {
        this.codiciFiscaliPasseggeri = codiciFiscaliPasseggeri;
    }
    // La data di prenotazione va decisa dal Service, usando now().

    public PrenotazioneRequest() {
    }

    public List<String> getCodiciFiscaliPasseggeri() {
        return codiciFiscaliPasseggeri;
    }

    public void setCodiciFiscaliPasseggeri(List<String> codiciFiscaliPasseggeri) {
        this.codiciFiscaliPasseggeri = codiciFiscaliPasseggeri;
    }
}
