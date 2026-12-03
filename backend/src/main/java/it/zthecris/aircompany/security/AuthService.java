package it.zthecris.aircompany.security;

import it.zthecris.aircompany.dto.request.auth.AuthRequest;
import it.zthecris.aircompany.dto.request.auth.RegisterRequest;
import it.zthecris.aircompany.dto.response.AuthResponse;
import it.zthecris.aircompany.repository.ClienteRepository;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final ClienteRepository clienteRepository;
    private final CustomUserDetailsService customUserDetailsService;

    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService, ClienteRepository clienteRepository, CustomUserDetailsService customUserDetailsService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.clienteRepository = clienteRepository;
        this.customUserDetailsService = customUserDetailsService;
    }

    public AuthResponse login(@Valid AuthRequest authRequest) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(authRequest.getCf(),authRequest.getPassword());
        authentication = authenticationManager.authenticate(authentication);
        return new AuthResponse(jwtService.generaToken(authentication));
    }
    public AuthResponse register(@Valid RegisterRequest registerRequest){
        // DA IMPLEMENTARE
    }
}
