package br.gov.caixa.course.mapper;

import br.gov.caixa.course.entities.Course;
import br.gov.caixa.course.resource.dtos.request.CourseRequest;
import br.gov.caixa.course.resource.dtos.response.CourseResponse;
import br.gov.caixa.lesson.mapper.LessonMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class CourseMapper {
    @Inject
    LessonMapper lessonMapper;

    public Course toEntity(CourseRequest courseRequest){
        return new Course(
                courseRequest.name()
        );
    }

    public CourseResponse toResponse(Course course){
        return new CourseResponse(
                course.getId(),
                course.getName(),
                lessonMapper.toResponse(
                        course.getLessons()
                )
        );
    }

    public List<CourseResponse> toResponse(List<Course> courses){
        List<CourseResponse> responseList = new ArrayList<>();
        for(Course c : courses){
            responseList.add(
                    new CourseResponse(
                            c.getId(),
                            c.getName(),
                            lessonMapper.toResponse(
                                    c.getLessons()
                            )
                    )
            );
        }
        return responseList;
    }
}
