package br.gov.caixa.course.service;

import br.gov.caixa.course.entities.Course;
import br.gov.caixa.course.repository.CourseRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;


@ApplicationScoped
public class CourseService {
    @Inject
    CourseRepository courseRepository;
    
    public List<Course> getAll(){
        return courseRepository.findAll().list();
    }

    @Transactional
    public Course create(Course course) {
        courseRepository.persist(course);
        return course;
    }

    @Transactional
    public Course update(Long id, Course courseData) {
        Course course = courseRepository.findById(id);
        if (course != null) {
            course.setName(courseData.getName());
            return course;
        }
        return null;
    }

    public Course getById(Long id) {
        return courseRepository.findById(id);
    }

    @Transactional
    public Boolean deleteById(Long id){
        Course course = courseRepository.findById(id);
        if (course != null){
            courseRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
