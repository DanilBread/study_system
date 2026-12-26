package ru.bread.study_system.dto.response;

import java.util.List;

public record TeachersResponse(
        List<TeacherDto> teachers,
        int pageNo,
        int pageSize,
        long totalElements,
        int totalPages,
        boolean last
) {
}
