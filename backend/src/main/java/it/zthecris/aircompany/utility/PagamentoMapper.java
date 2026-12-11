package it.zthecris.aircompany.utility;

import it.zthecris.aircompany.dto.response.PagamentoResponse;
import it.zthecris.aircompany.entity.Pagamento;
import org.springframework.stereotype.Component;

@Component
public class PagamentoMapper {
    private final PrenotazioneMapper prenotazioneMapper;

    public PagamentoMapper(PrenotazioneMapper prenotazioneMapper) {
        this.prenotazioneMapper = prenotazioneMapper;
    }

    public PagamentoResponse toPagamentoResponse(Pagamento pagamento){
        return new PagamentoResponse(
                pagamento.getId(),
                pagamento.getImporto(),
                pagamento.getValuta(),
                pagamento.getMetodo(),
                pagamento.getCodiceTransazione(),
                pagamento.getDataPagamento(),
                prenotazioneMapper.toPrenotazioneResponse(pagamento.getPrenotazione()),
                pagamento.getStatoPagamento().getNome()
        );
    }

}
