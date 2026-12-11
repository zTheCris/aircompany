package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.StatoPagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StatoPagamentoRepository extends JpaRepository<StatoPagamento,Integer> {
    Optional<StatoPagamento> findByNome(String nome);
}
