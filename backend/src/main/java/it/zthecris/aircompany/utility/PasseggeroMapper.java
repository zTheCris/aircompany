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

    public void updatePasseggero(Passeggero passeggero, PasseggeroRequest passeggeroRequest){
        passeggero.setCf(passeggeroRequest.getCf());
        passeggero.setNome(passeggeroRequest.getNome());
        passeggero.setCognome(passeggeroRequest.getCognome());
        passeggero.setData(passeggeroRequest.getData());
        passeggero.setTipoDocumento(passeggeroRequest.getTipoDocumento());
        passeggero.setNumeroDocumento(passeggeroRequest.getNumeroDocumento());
        passeggero.setPaeseEmittente(passeggeroRequest.getPaeseEmittente());
    }
}
