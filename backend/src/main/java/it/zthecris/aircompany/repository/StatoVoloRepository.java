package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.StatoVolo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StatoVoloRepository extends JpaRepository<StatoVolo, Integer> {
    Optional<StatoVolo> findByNome(String nome);
}
