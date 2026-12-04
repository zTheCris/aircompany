package it.zthecris.aircompany.utility;

import it.zthecris.aircompany.dto.request.AereoRequest;
import it.zthecris.aircompany.dto.response.AereoResponse;
import it.zthecris.aircompany.entity.Aereo;
import it.zthecris.aircompany.repository.AereoRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Component;

@Component
public class AereoMapper {
    private final AereoRepository aereoRepository;

    public AereoMapper(AereoRepository aereoRepository) {
        this.aereoRepository = aereoRepository;
    }

    public Aereo toAereo(@Valid AereoRequest aereoRequest){
        Aereo aereo =new Aereo();
        aereo.setProduttore(aereoRequest.getProduttore());
        aereo.setNome(aereoRequest.getNome());
        aereo.setPeso(aereoRequest.getPeso());
        aereo.setNumeroPosti(aereoRequest.getNumeroPosti());
        aereo.setCodiceRegistrazione(aereoRequest.getCodiceRegistrazione());
        aereo.setAutonomia(aereoRequest.getAutonomia());
        return aereo;
    }


    public AereoResponse toAereoResponse(Aereo aereo){
        AereoResponse aereoResponse = new AereoResponse();
        aereoResponse.setId(aereo.getId());
        aereoResponse.setProduttore(aereo.getProduttore());
        aereoResponse.setNome(aereo.getNome());
        aereoResponse.setPeso(aereo.getPeso());
        aereoResponse.setNumeroPosti(aereo.getNumeroPosti());
        aereoResponse.setCodiceRegistrazione(aereo.getCodiceRegistrazione());
        aereoResponse.setAutonomia(aereo.getAutonomia());
        return aereoResponse;
    }

    public void aggiornaCampiAereo(Aereo aereo, AereoRequest aereoRequest){
        aereo.setProduttore(aereoRequest.getProduttore());
        aereo.setNome(aereoRequest.getNome());
        aereo.setPeso(aereoRequest.getPeso());
        aereo.setNumeroPosti(aereoRequest.getNumeroPosti());
        aereo.setCodiceRegistrazione(aereoRequest.getCodiceRegistrazione());
        aereo.setAutonomia(aereoRequest.getAutonomia());
    }
}
