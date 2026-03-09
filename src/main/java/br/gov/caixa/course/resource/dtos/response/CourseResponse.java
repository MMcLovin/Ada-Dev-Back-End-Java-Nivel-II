package br.gov.caixa.course.resource.dtos.response;

import br.gov.caixa.lesson.resource.dtos.response.LessonResponse;

import java.util.List;

public record CourseResponse(
        Long id,
        String name,
        List<LessonResponse> lessons
) {
}
