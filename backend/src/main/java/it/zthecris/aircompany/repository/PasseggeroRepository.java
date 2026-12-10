package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.Passeggero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PasseggeroRepository extends JpaRepository<Passeggero,Integer> {
    Optional<Passeggero> findByCf(String cf);
}
