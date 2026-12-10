package it.zthecris.aircompany.utility;

import it.zthecris.aircompany.dto.response.PrenotazioneResponse;
import it.zthecris.aircompany.entity.Prenotazione;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class PrenotazioneMapper {
    private final PasseggeroMapper passeggeroMapper;

    public PrenotazioneMapper(PasseggeroMapper passeggeroMapper) {
        this.passeggeroMapper = passeggeroMapper;
    }

    public PrenotazioneResponse toPrenotazioneResponse(Prenotazione prenotazione){
        return new PrenotazioneResponse(
                prenotazione.getId(),
                prenotazione.getDataPrenotazione(),
                prenotazione.getStatoPrenotazione().getNome(),
                prenotazione.getPasseggeri()
                        .stream()
                        .map(passeggeroMapper::toPasseggeroResponse)
                        .collect(Collectors.toSet())

        );
    }

}
