package ru.bread.study_system.service.impl;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import ru.bread.study_system.dto.request.CreateStudyGroupRequest;
import ru.bread.study_system.dto.response.PageResponse;
import ru.bread.study_system.dto.response.StudyGroupDto;
import ru.bread.study_system.exception.StudyGroupIdNotFoundException;
import ru.bread.study_system.mapper.StudyGroupMapper;
import ru.bread.study_system.model.StudyGroup;
import ru.bread.study_system.repository.StudyGroupsRepository;
import ru.bread.study_system.service.CrudService;

public class StudyGroupService implements CrudService<Long, CreateStudyGroupRequest,
        CreateStudyGroupRequest, StudyGroupDto> {

    private final StudyGroupsRepository studyGroupsRepository;
    private final StudyGroupMapper studyGroupMapper;

    public StudyGroupService(StudyGroupsRepository studyGroupsRepository, StudyGroupMapper studyGroupMapper) {
        this.studyGroupsRepository = studyGroupsRepository;
        this.studyGroupMapper = studyGroupMapper;
    }

    @Override
    public StudyGroupDto create(CreateStudyGroupRequest request) {
        StudyGroup saved = studyGroupsRepository.save(studyGroupMapper.toEntity(request));
        return studyGroupMapper.toDto(saved);
    }

    @Override
    public StudyGroupDto getById(Long id) {
        return studyGroupsRepository.findById(id)
                .map(studyGroupMapper::toDto)
                .orElseThrow(() -> new StudyGroupIdNotFoundException(id));
    }

    @Override
    public PageResponse<StudyGroupDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort.Direction direction = sortDir.equalsIgnoreCase("desc")
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(pageNo, pageSize, Sort.by(direction, sortBy));

        return PageResponse.from(
                studyGroupsRepository.findAll(pageable).map(studyGroupMapper::toDto)
        );
    }

    @Override
    public StudyGroupDto update(Long id, CreateStudyGroupRequest request) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
