package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.Volo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VoloRepository extends JpaRepository<Volo,Integer> {
    Optional<Volo> findByNumeroVolo(String numeroVolo);
}
