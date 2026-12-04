package it.zthecris.aircompany.security;

import it.zthecris.aircompany.dto.request.auth.AuthRequest;
import it.zthecris.aircompany.dto.request.auth.RegisterRequest;
import it.zthecris.aircompany.dto.response.AuthResponse;
import it.zthecris.aircompany.entity.Cliente;
import it.zthecris.aircompany.exception.ClienteAlreadyExistsException;
import it.zthecris.aircompany.exception.PasswordInvalidException;
import it.zthecris.aircompany.repository.ClienteRepository;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final ClienteRepository clienteRepository;
    private final CustomUserDetailsService customUserDetailsService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService, ClienteRepository clienteRepository, CustomUserDetailsService customUserDetailsService, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.clienteRepository = clienteRepository;
        this.customUserDetailsService = customUserDetailsService;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse login(@Valid AuthRequest authRequest) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(authRequest.getCf(),authRequest.getPassword());
        authentication = authenticationManager.authenticate(authentication);
        return new AuthResponse(jwtService.generaToken(authentication));
    }

    public AuthResponse register(@Valid RegisterRequest registerRequest){
        // DA IMPLEMENTARE
        if(clienteRepository.existsById(registerRequest.getCf()))
            throw new ClienteAlreadyExistsException("Il cliente è già registrato.");
        Cliente cliente = new Cliente();
        cliente.setCf(registerRequest.getCf());
        cliente.setNome(registerRequest.getNome());
        cliente.setCognome(registerRequest.getCognome());
        cliente.setData(registerRequest.getData());
        if(!validaPassword(registerRequest.getPassword()))
            // Se non è valida, devo lanciare l'exception.
            throw new PasswordInvalidException("La password è invalida. La password deve almeno 8 caratter, una lettra minuscola, una maiuscola, e un carattere speciale.");
        cliente.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        // Lo salvo nel db.
        Cliente clienteSalvato = clienteRepository.save(cliente);
        // Devo autenticare l'utente, per vedere se i dati nel Database e la richiesta di registrazione coincidiono.
        // All'autenticazione della password, devo salvare la password NON criptata.
        Authentication authentication = new UsernamePasswordAuthenticationToken(clienteSalvato.getCf(), registerRequest.getPassword());
        // Lo devo autenticare.
        authenticationManager.authenticate(authentication);
        // Ora se è autenticato, genero il token.
        return new AuthResponse(jwtService.generaToken(authentication));
    }

    /**
     * Una password è valida solo, e solo se:
     * - Contiene almeno 8 caratteri
     * - Contiene almeno una lettera maiuscola
     * - Contiene almeno una lettera minuscola
     * - Contiene almeno un numero
     * - Contiene almeno un carattere speciale
     *
     * @param password la password da validare.
     * @return true se la password è valida, false altrimenti.
     */
    private boolean validaPassword(String password) {
        password = password.strip();
        if(password.length()<8)
            throw new PasswordInvalidException("Password invalida.");
        boolean hasMaiuscola = false;
        boolean hasMinuscola = false;
        boolean hasNumber = false;
        boolean hasSpecialChar = false;
        for (Character c: password.toCharArray()){
            // Se il carattere è una minuscola
            if(c >= 97 && c <=122) {
                hasMinuscola = true;
                continue;
            }
            // Se il carattere è una maiuscola
            if (c>=65 && c <= 90) {
                hasMaiuscola = true;
                continue;
            }
            if ( (c >=33 && c <= 47) || (c >= 58 && c <= 64) ) {
                hasSpecialChar = true;
                continue;
            }
            if (c >= 48 && c <= 57) {
                hasNumber = true;
            }
        }
        // Se
        return (hasMaiuscola && hasMinuscola && hasNumber && hasSpecialChar);
        // In alternativa, si possono usare i metodi statici della classe Character.
    }
}
