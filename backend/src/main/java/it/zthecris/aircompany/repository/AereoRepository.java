package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.Aereo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AereoRepository extends JpaRepository<Aereo,Integer> {
    List<Aereo> findByNomeContainingIgnoreCase(String nome);

    boolean existsByCodiceRegistrazione(String codiceRegistrazione);

    List<Aereo> findByProduttoreContainingIgnoreCase(String produttore);
}
