package br.gov.caixa.lesson.mapper;

import br.gov.caixa.lesson.entities.Lesson;
import br.gov.caixa.lesson.resource.dtos.request.LessonRequest;
import br.gov.caixa.lesson.resource.dtos.response.LessonResponse;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class LessonMapper {
    public Lesson toEntity(LessonRequest lessonRequest){
        return new Lesson(
          lessonRequest.name()
        );
    }

    public LessonResponse toResponse(Lesson lesson){
        return new LessonResponse(
                lesson.getId(),
                lesson.getName()
        );
    }

    public List<LessonResponse> toResponse(List<Lesson> lessons){
        List<LessonResponse> responseList = new ArrayList<>();
        for(Lesson l : lessons){
            responseList.add(
                new LessonResponse(
                        l.getId(),
                        l.getName()
                )
            );
        }
        return responseList;
    }
}
