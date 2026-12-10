package it.zthecris.aircompany.utility;

import it.zthecris.aircompany.dto.request.PasseggeroRequest;
import it.zthecris.aircompany.dto.response.PasseggeroResponse;
import it.zthecris.aircompany.entity.Passeggero;
import org.springframework.stereotype.Component;

@Component
public class PasseggeroMapper {
    public PasseggeroResponse toPasseggeroResponse(Passeggero passeggero){
        return new PasseggeroResponse(
                passeggero.getId(),
                passeggero.getCf(),
                passeggero.getNome(),
                passeggero.getCognome(),
                passeggero.getData(),
                passeggero.getTipoDocumento(),
                passeggero.getPaeseEmittente(),
                passeggero.getNumeroDocumento()
        );
    }
    public Passeggero toPasseggero(PasseggeroRequest passeggeroRequest){
        Passeggero passeggero = new Passeggero();
        passeggero.setCf(passeggeroRequest.getCf());
        passeggero.setNome(passeggeroRequest.getNome());
        passeggero.setCognome(passeggeroRequest.getCognome());
        passeggero.setData(passeggeroRequest.getData());
        passeggero.setTipoDocumento(passeggeroRequest.getTipoDocumento());
        passeggero.setNumeroDocumento(passeggeroRequest.getNumeroDocumento());
        passeggero.setPaeseEmittente(passeggeroRequest.getPaeseEmittente());
        // La prenotazione va gestita dal service.
        return passeggero;
    }

    /**
     * L'aggiornamento del passeggero avviene solo se il codice fiscale, il nome, il cognome, la data di nascita, il tipo di documento, il paese emittente e il numero del documento sono diversi da quelli già presenti nel passeggero.
     * (non ha senso aggiornare un passeggero con gli stessi dati).
     * @param passeggero
     * @param passeggeroRequest
     */
    public void updatePasseggero(Passeggero passeggero, PasseggeroRequest passeggeroRequest){
        if(!passeggero.getCf().equalsIgnoreCase(passeggeroRequest.getCf()))
            passeggero.setCf(passeggeroRequest.getCf());
        if(!passeggero.getNome().equalsIgnoreCase(passeggeroRequest.getNome()))
            passeggero.setNome(passeggeroRequest.getNome());
        if(!passeggero.getCognome().equalsIgnoreCase(passeggeroRequest.getCognome()))
            passeggero.setCognome(passeggeroRequest.getCognome());
        if(!passeggero.getData().equals(passeggeroRequest.getData()))
            passeggero.setData(passeggeroRequest.getData());
        if(!passeggero.getTipoDocumento().equals(passeggeroRequest.getTipoDocumento()))
            passeggero.setTipoDocumento(passeggeroRequest.getTipoDocumento());
        if(!passeggero.getPaeseEmittente().equalsIgnoreCase(passeggeroRequest.getPaeseEmittente()))
            passeggero.setPaeseEmittente(passeggeroRequest.getPaeseEmittente());
        if(!passeggero.getNumeroDocumento().equalsIgnoreCase(passeggeroRequest.getNumeroDocumento()))
            passeggero.setNumeroDocumento(passeggeroRequest.getNumeroDocumento());
    }
}
