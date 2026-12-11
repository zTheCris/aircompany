package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.Pagamento;
import it.zthecris.aircompany.entity.Prenotazione;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PagamentoRepository extends JpaRepository<Pagamento,Integer> {
    List<Pagamento> findAllByPrenotazione(Prenotazione prenotazione);

    boolean existsByPrenotazione(Prenotazione prenotazione);
}
