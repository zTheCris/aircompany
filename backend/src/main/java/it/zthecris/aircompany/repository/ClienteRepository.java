package it.zthecris.aircompany.repository;

import it.zthecris.aircompany.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente,String> {

}
