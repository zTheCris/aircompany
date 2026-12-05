package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.PrenotazioneCliente;
import it.zthecris.aircompany.entity.ids.PrenotazioneClienteId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrenotazioneClienteRepository extends JpaRepository<PrenotazioneCliente, PrenotazioneClienteId> {
}
