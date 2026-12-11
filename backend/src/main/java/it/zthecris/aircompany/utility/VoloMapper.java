package it.zthecris.aircompany.utility;

import it.zthecris.aircompany.dto.request.VoloRequest;
import it.zthecris.aircompany.dto.response.VoloResponse;
import it.zthecris.aircompany.entity.Volo;
import org.springframework.stereotype.Component;

@Component
public class VoloMapper {
    private final AereoMapper aereoMapper;
    private final AeroportoMapper aeroportoMapper;

    public VoloMapper(AereoMapper aereoMapper, AeroportoMapper aeroportoMapper) {
        this.aereoMapper = aereoMapper;
        this.aeroportoMapper = aeroportoMapper;
    }

    public Volo toVolo(VoloRequest voloRequest){
        Volo volo = new Volo();
        volo.setNumeroVolo(voloRequest.getNumeroVolo());
        volo.setOrarioPartenza(voloRequest.getOrarioPartenza());
        volo.setOrarioArrivo(voloRequest.getOrarioArrivo());
        volo.setPrezzoBase(voloRequest.getPrezzoBase());
        volo.setValuta(voloRequest.getValuta());
        // Le foreign key e il prezzo vanno settati dal service.
        return volo;
    }
    public VoloResponse toVoloResponse(Volo volo){
        // Uso il costruttore del DTO perchè in quanto più semplice.
        return new VoloResponse(
                volo.getId(),
                volo.getNumeroVolo(),
                aereoMapper.toAereoResponse(volo.getAereo()),
                aeroportoMapper.toAeroportoResponse(volo.getAeroportoPartenza()),
                aeroportoMapper.toAeroportoResponse(volo.getAeroportoDestinazione()),
                volo.getStato().getNome(),
                volo.getOrarioPartenza(),
                volo.getOrarioArrivo(),
                volo.getPrezzoBase(),
                volo.getValuta()
        );
    }
    public void updateVoloFromRequest(Volo volo, VoloRequest voloRequest){
        volo.setNumeroVolo(voloRequest.getNumeroVolo());
        volo.setOrarioPartenza(voloRequest.getOrarioPartenza());
        volo.setOrarioArrivo(voloRequest.getOrarioArrivo());
        volo.setPrezzoBase(voloRequest.getPrezzoBase());
        volo.setValuta(voloRequest.getValuta());
        // Le foreign key vanno settate dal service.
    }
}
