package ru.bread.study_system.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateCourseRequest(

        @NotBlank(message = "Название обязательно")
        @Size(max = 200, message = "Название не должно быть длиннее 200 символов")
        String name,

        String description,

        @NotNull(message = "Преподаватель обязателен")
        @Positive(message = "Некорректный id преподавателя")
        Long teacherId
) {
}
