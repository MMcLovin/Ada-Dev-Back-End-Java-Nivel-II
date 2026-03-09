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
    public Lesson create(Long courseId, Lesson lesson) {
        var course = courseRepository.findById(courseId);
        if (course != null) {
            lesson.setCourse(course);
            lessonRepository.persist(lesson);
            return lesson;
        }
        return null;
    }

    public List<Lesson> getLessons(Long courseId) {
        return lessonRepository.find("course.id", courseId).list();
    }
}
