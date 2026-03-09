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
    public void create(){}

    @Transactional
    public void update(){}

    public Boolean deleteById(Long id){
        Course course = courseRepository.findById(id);
        if (course != null){
            courseRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
