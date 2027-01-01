package ru.bread.study_system.dto.response;

public record CourseDto(
        Long id,
        String name,
        String description,
        Long teacherId
) {
}
