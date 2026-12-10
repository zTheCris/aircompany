package it.zthecris.aircompany.security;

import it.zthecris.aircompany.entity.Cliente;
import it.zthecris.aircompany.exception.ClienteNotFoundException;
import it.zthecris.aircompany.repository.ClienteRepository;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final ClienteRepository clienteRepository;

    public CustomUserDetailsService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    @NullMarked
    public UserDetails loadUserByUsername(String cf) throws UsernameNotFoundException {
        Cliente cliente = clienteRepository.findById(cf).orElseThrow(() -> new ClienteNotFoundException("Cliente non trovato."));
        // Per mettere un utente admin, possiamo o gestirlo lato database dove c'è il campo "RUOLO" e può essere
        // modificato da un amministratore, oppure lo mettiamo lato Java tramite condizione, ad esempio se il CF è di qualcuno.
        if(cliente.getCf().equalsIgnoreCase("PRZCST06P21H501E"))
            return User.builder()
                    .username(cliente.getCf())
                    .password(cliente.getPassword())
                    .roles("ADMIN")
                    .build();
        // Ritorno l'oggetto UserDetails.
        return User.builder()
                .username(cliente.getCf())
                .password(cliente.getPassword())
                .roles("USER")
                .build();
    }
}
