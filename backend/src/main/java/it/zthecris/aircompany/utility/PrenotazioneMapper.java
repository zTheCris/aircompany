package it.zthecris.aircompany.utility;

import it.zthecris.aircompany.dto.response.PrenotazioneResponse;
import it.zthecris.aircompany.entity.Prenotazione;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class PrenotazioneMapper {
    private final PasseggeroMapper passeggeroMapper;
    private final ClienteMapper clienteMapper;

    public PrenotazioneMapper(PasseggeroMapper passeggeroMapper, ClienteMapper clienteMapper) {
        this.passeggeroMapper = passeggeroMapper;
        this.clienteMapper = clienteMapper;
    }

    public PrenotazioneResponse toPrenotazioneResponse(Prenotazione prenotazione){
        return new PrenotazioneResponse(
                prenotazione.getId(),
                prenotazione.getVolo().getNumeroVolo(),
                prenotazione.getVolo().getAeroportoPartenza().getNome(),
                prenotazione.getVolo().getAeroportoDestinazione().getNome(),
                prenotazione.getDataPrenotazione(),
                prenotazione.getStatoPrenotazione().getNome(),
                clienteMapper.toClienteResponse(prenotazione.getCliente()),
                prenotazione.getPasseggeri().stream()
                        .map(passeggeroMapper::toPasseggeroResponse)
                        .collect(Collectors.toSet())
        );
    }
    public void updatePrenotazione(Prenotazione prenotazioneVecchia, Prenotazione prenotazioneNuova){
        // Aggiorno tutti i campi tranne l'id, la data di prenotazione e il cliente che ha effettuato la prenotazione.
        prenotazioneVecchia.setStatoPrenotazione(prenotazioneNuova.getStatoPrenotazione());
        prenotazioneVecchia.setVolo(prenotazioneNuova.getVolo());
        prenotazioneVecchia.setPasseggeri(prenotazioneNuova.getPasseggeri());

    }

}
