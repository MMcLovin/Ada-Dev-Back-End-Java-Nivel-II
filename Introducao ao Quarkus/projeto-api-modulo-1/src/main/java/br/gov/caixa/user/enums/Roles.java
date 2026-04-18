package br.gov.caixa.user.enums;

import br.gov.caixa.shared.constants.UserRoles;
import lombok.Getter;

@Getter
public enum Roles {
    USER(UserRoles.USER),
    ADMIN(UserRoles.ADMIN);

    private final String description;

    Roles(String role){
        this.description = role;
    }
}
