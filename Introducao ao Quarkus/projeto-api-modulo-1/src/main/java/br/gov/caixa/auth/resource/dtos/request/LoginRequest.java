package br.gov.caixa.auth.resource.dtos.request;

import br.gov.caixa.shared.constants.UserMessages;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = UserMessages.EMAIL_REQUIRED)
        String email,
        @NotBlank(message = UserMessages.PASSWORD_REQUIRED)
        String password
) {
}
