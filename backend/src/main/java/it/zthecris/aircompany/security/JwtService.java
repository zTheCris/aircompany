package it.zthecris.aircompany.security;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {
    private final SecretKey secretKey;
    // 24 ore
    private final Integer SCADENZA_TOKEN = 86400000;
    public JwtService(@Value("${JWT_SECRET}")String envKey) {
        secretKey = Keys.hmacShaKeyFor(envKey.getBytes());
    }
    public String generaToken(Authentication authentication){
        return Jwts.builder()
                .subject(authentication.getName())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+SCADENZA_TOKEN))
                .signWith(secretKey)
                .compact();
    }
    public String estraiUsername(String token) {
        return Jwts.parser()
                // Verifico che il token sia stato firmato con la chiave dal .env
                .verifyWith(secretKey)
                // Dopo che ho verificato, costruisco l'oggetto JwtParser
                .build()
                // Estraggo i Claims (le 3 parti del token)
                .parseSignedClaims(token)
                // Estraggo il payload
                .getPayload()
                // Estraggo il subject, ovvero username
                .getSubject();
    }
    public boolean verificaToken(String token){
        try {
            estraiUsername(token);
            return true;
        } catch(JwtException | IllegalArgumentException e ) {
            // Qualcosa è andato male, il token non è valido.
            return false;
        }
    }
}
