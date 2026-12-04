package it.zthecris.aircompany.utility;

import it.zthecris.aircompany.dto.request.AeroportoRequest;
import it.zthecris.aircompany.dto.response.AeroportoResponse;
import it.zthecris.aircompany.entity.Aeroporto;
import org.springframework.stereotype.Component;

@Component
public class AeroportoMapper {
    public Aeroporto toAeroporto(AeroportoRequest aeroportoRequest){
        Aeroporto aeroporto = new Aeroporto();
        aeroporto.setCodiceAeroporto(aeroportoRequest.getCodiceAeroporto());
        aeroporto.setNome(aeroportoRequest.getNome());
        aeroporto.setCitta(aeroportoRequest.getCitta());
        aeroporto.setPiste(aeroportoRequest.getPiste());
        return aeroporto;
    }
    public AeroportoResponse toAeroportoResponse(Aeroporto aeroporto){
        AeroportoResponse aeroportoResponse = new AeroportoResponse();
        aeroportoResponse.setCodiceAeroporto(aeroporto.getCodiceAeroporto());
        aeroportoResponse.setNome(aeroporto.getNome());
        aeroportoResponse.setCitta(aeroporto.getCitta());
        aeroportoResponse.setPiste(aeroporto.getPiste());
        return aeroportoResponse;
    }
    public void updateAeroporto(Aeroporto aeroporto, AeroportoRequest aeroportoRequest){
        aeroporto.setCodiceAeroporto(aeroportoRequest.getCodiceAeroporto());
        aeroporto.setNome(aeroportoRequest.getNome());
        aeroporto.setCitta(aeroportoRequest.getCitta());
        aeroporto.setPiste(aeroportoRequest.getPiste());
    }
}
