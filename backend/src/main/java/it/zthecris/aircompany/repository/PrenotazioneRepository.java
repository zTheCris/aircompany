package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.Prenotazione;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrenotazioneRepository extends JpaRepository<Prenotazione,Integer> {
}
