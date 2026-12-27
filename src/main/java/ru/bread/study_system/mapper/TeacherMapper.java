package ru.bread.study_system.mapper;

import org.mapstruct.Mapper;
import ru.bread.study_system.dto.request.CreateTeacherRequest;
import ru.bread.study_system.dto.response.TeacherDto;
import ru.bread.study_system.model.Teacher;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    TeacherDto toDto(Teacher teacher);

    Teacher toEntity(CreateTeacherRequest dto);
}
