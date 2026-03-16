package br.gov.caixa.lesson.repository;

import br.gov.caixa.lesson.entities.Lesson;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LessonRepository implements PanacheRepository<Lesson> {
}
