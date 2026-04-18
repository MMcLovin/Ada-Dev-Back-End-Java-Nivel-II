package br.gov.caixa.user.service;

import br.gov.caixa.shared.constants.UserMessages;
import br.gov.caixa.shared.exceptions.ConflictException;
import br.gov.caixa.user.entities.User;
import br.gov.caixa.user.enums.Roles;
import br.gov.caixa.user.repository.UserRepository;
import io.quarkus.elytron.security.common.BcryptUtil;
import io.quarkus.runtime.Startup;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.Getter;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@ApplicationScoped
@Getter
public class UserService {
    @Inject
    UserRepository userRepository;

    private String generatePasswordHash(String plainTextPassword){
        return BcryptUtil.bcryptHash(plainTextPassword);
    }

    public Boolean isRegistered(String email){
        return userRepository.findByEmail(email) != null;
    }

    public Set<String> toStringSet(Set<Roles> rolesEnumSet){
        if(rolesEnumSet == null || rolesEnumSet.isEmpty()){
            return Collections.emptySet();
        }
        return rolesEnumSet.stream().map(Roles::getDescription).collect(Collectors.toSet());
    }

    @Transactional
    public User create(User user){
        if(isRegistered(user.getEmail())) throw new ConflictException(UserMessages.EXISTING_USER);
        String hash = generatePasswordHash(user.getPassword());
        user.setPassword(hash);
        user.getRolesSet().add(Roles.USER);
        userRepository.persist(user);
        return user;
    }

    @Startup
    @Transactional
    public void createAdmin(){
        User admin = new User("admin", "admin", "admin");
        admin.getRolesSet().add(Roles.ADMIN);
        create(admin);
    }
}
