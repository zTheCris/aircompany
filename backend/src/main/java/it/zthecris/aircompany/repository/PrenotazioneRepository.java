package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.Cliente;
import it.zthecris.aircompany.entity.Prenotazione;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrenotazioneRepository extends JpaRepository<Prenotazione,Integer> {
    List<Prenotazione> findAllByPasseggeri_Cf(String passeggeriCf);

    List<Prenotazione> findAllByCliente(Cliente cliente);

    List<Prenotazione> findByStatoPrenotazione_Nome(String statoPrenotazioneNome);

}
