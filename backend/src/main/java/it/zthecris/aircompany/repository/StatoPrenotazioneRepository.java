package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.StatoPrenotazione;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StatoPrenotazioneRepository extends JpaRepository<StatoPrenotazione,Integer> {

    Optional<StatoPrenotazione> findByNome(String nome);
}
