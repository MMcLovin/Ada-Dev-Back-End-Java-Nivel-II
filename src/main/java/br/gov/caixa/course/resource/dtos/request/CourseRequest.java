package br.gov.caixa.course.resource.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CourseRequest(
        @NotNull
        @NotBlank
        @Size(min = 3)
        String name
) {
}
