package br.gov.caixa.user.mapper;

import br.gov.caixa.user.entities.User;
import br.gov.caixa.user.resource.dtos.request.UserRequest;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UserMapper {
    public User toEntity(UserRequest request){
        return new User(
                request.name(),
                request.email(),
                request.password()
        );
    };
}
