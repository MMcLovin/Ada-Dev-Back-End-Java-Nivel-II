package br.gov.caixa.lesson.service;

import br.gov.caixa.course.repository.CourseRepository;
import br.gov.caixa.lesson.entities.Lesson;
import br.gov.caixa.lesson.repository.LessonRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class LessonService {
    @Inject
    LessonRepository lessonRepository;

    @Inject
    CourseRepository courseRepository;

    @Transactional
    public Lesson create(Lesson lesson){
        lessonRepository.persist(lesson);
        return lesson;
    }

    public List<Lesson> getLessons(Long courseId) {
        //todo: fazer o hql
        return null;
    }
}
