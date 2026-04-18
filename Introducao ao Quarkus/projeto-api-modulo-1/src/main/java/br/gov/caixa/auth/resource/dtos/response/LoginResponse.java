package br.gov.caixa.auth.resource.dtos.response;

import org.eclipse.microprofile.config.inject.ConfigProperty;

public record LoginResponse(
        String token,
        Long expiresIn
) {
}
