package ru.bread.study_system.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.bread.study_system.dto.request.CreateCourseRequest;
import ru.bread.study_system.dto.response.CourseDto;
import ru.bread.study_system.model.Course;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "groups", ignore = true)
    Course toEntity(CreateCourseRequest dto);

    @Mapping(target = "teacherId", source = "teacher.id")
    CourseDto toDto(Course course);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "groups", ignore = true)
    void update(CreateCourseRequest request, @MappingTarget Course course);
}
