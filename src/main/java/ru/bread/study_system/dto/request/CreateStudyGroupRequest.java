package ru.bread.study_system.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateStudyGroupRequest(

        @NotBlank(message = "Название обязательно")
        @Size(max = 100, message = "Название не должно быть длиннее 100 символов")
        String name
) {
}
