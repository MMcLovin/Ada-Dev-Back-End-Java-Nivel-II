package br.gov.caixa.auth.service;

import br.gov.caixa.shared.constants.UserMessages;
import br.gov.caixa.user.entities.User;
import br.gov.caixa.user.service.UserService;
import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Set;

@ApplicationScoped
public class LoginService {
    @Inject
    UserService userService;

    @Inject
    TokenService tokenService;

    public Boolean comparePasswordHash(String plainTextPassword, String passwordHash){
        return BcryptUtil.matches(plainTextPassword, passwordHash);
    }

    public String login(String email, String plainTextPassword){
        User registeredUser = userService.getUserRepository().findByEmail(email);
        if(registeredUser == null || !comparePasswordHash(plainTextPassword, registeredUser.getPassword())){
            throw new RuntimeException(UserMessages.INVALID_CREDENTIALS);
        }
        Set<String> roles = userService.toStringSet(registeredUser.getRolesSet());
        return tokenService.generateToken(email, roles);
    }
}
