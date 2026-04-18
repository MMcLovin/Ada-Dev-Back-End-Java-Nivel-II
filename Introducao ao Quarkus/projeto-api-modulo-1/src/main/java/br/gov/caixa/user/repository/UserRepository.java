package br.gov.caixa.user.repository;

import br.gov.caixa.user.entities.User;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UserRepository implements PanacheRepository<User> {
    public User findByEmail(String informedEmail){
        return getSession().createQuery("""
            FROM User u
            WHERE u.email = :informedEmail
        """, User.class)
        .setParameter("informedEmail", informedEmail)
        .getSingleResultOrNull();
    }
}
