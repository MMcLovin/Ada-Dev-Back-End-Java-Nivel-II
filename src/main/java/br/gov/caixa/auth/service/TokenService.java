package br.gov.caixa.auth.service;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.Set;

@ApplicationScoped
public class TokenService {
    @ConfigProperty(name = "smallrye.jwt.new-token.issuer")
    String issuerAddress;

    @ConfigProperty(name = "smallrye.jwt.new-token.expires-in")
    Long expirationTime;

    public String generateToken(String email, Set<String> roles){
        return Jwt.issuer(issuerAddress)
                .subject(email)
                .groups(roles)
                .expiresIn(expirationTime)
                .sign();
    }
}
