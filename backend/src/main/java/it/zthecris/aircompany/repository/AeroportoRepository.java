package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.Aeroporto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AeroportoRepository extends JpaRepository<Aeroporto, String> {
}
