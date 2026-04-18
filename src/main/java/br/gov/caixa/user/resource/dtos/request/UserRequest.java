package br.gov.caixa.user.resource.dtos.request;

import br.gov.caixa.shared.constants.UserMessages;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(
        @NotBlank(message = UserMessages.USERNAME_REQUIRED)
        String name,
        @Email(message = UserMessages.INVALID_EMAIL)
        String email,
        @NotBlank(message = UserMessages.PASSWORD_REQUIRED)
        @Size(min = 8, message = UserMessages.WEAK_PASSWORD)
        String password
) {
}
