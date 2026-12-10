package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.Passeggero;
import it.zthecris.aircompany.entity.Prenotazione;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PasseggeroRepository extends JpaRepository<Passeggero,Integer> {
    Passeggero findByCfAndPrenotazione(String cf, Prenotazione prenotazione);

    boolean existsByCf(String cf);

    boolean existsByCfAndPrenotazione(String cf, Prenotazione prenotazione);
}
