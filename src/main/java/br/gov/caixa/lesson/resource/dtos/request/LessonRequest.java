package br.gov.caixa.lesson.resource.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LessonRequest(
        @NotNull
        @NotBlank
        String name
) {
}
