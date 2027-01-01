package ru.bread.study_system.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import ru.bread.study_system.dto.request.CreateStudyGroupRequest;
import ru.bread.study_system.dto.response.StudyGroupDto;
import ru.bread.study_system.model.StudyGroup;

@Mapper(componentModel = "spring")
public interface StudyGroupMapper {

    StudyGroupDto toDto(StudyGroup studyGroup);

    StudyGroup toEntity(CreateStudyGroupRequest dto);

    void update(CreateStudyGroupRequest request, @MappingTarget StudyGroup studyGroup);
}
