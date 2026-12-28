package ru.bread.study_system.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTeacherRequest(

        @NotBlank(message = "Имя обязательно")
        @Size(max = 100, message = "Имя не должно быть длиннее 100 символов")
        String firstName,

        @NotBlank(message = "Фамилия обязательна")
        @Size(max = 100, message = "Фамилия не должна быть длиннее 100 символов")
        String lastName
) {
}
