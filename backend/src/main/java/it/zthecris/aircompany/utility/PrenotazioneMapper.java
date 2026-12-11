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
                        .collect(Collectors.toSet()),
                prenotazione.getPrezzoPrenotato(),
                prenotazione.getImportoTotale(),
                prenotazione.getValuta()
        );
    }

}
