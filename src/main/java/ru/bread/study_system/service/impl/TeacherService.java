package ru.bread.study_system.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import ru.bread.study_system.dto.request.CreateTeacherRequest;
import ru.bread.study_system.dto.response.TeacherDto;
import ru.bread.study_system.dto.response.TeacherResponse;
import ru.bread.study_system.dto.response.TeachersResponse;
import ru.bread.study_system.exception.TeacherIdNotFoundException;
import ru.bread.study_system.mapper.TeacherMapper;
import ru.bread.study_system.model.Teacher;
import ru.bread.study_system.repository.TeacherRepository;
import ru.bread.study_system.service.CrudService;

import java.util.List;

public class TeacherService implements CrudService<Long, CreateTeacherRequest,
        CreateTeacherRequest, TeacherResponse, TeachersResponse> {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    public TeacherService(TeacherRepository teacherRepository, TeacherMapper teacherMapper) {
        this.teacherRepository = teacherRepository;
        this.teacherMapper = teacherMapper;
    }

    @Override
    public TeacherResponse create(CreateTeacherRequest request) {
        return null;
    }

    @Override
    public TeacherResponse getById(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new TeacherIdNotFoundException(id));
        TeacherDto dto = teacherMapper.toDto(teacher);
        return new TeacherResponse(dto);
    }

    @Override
    public TeachersResponse getAll(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending() :
            Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Teacher> teachers = teacherRepository.findAll(pageable);

        List<TeacherDto> teacherDtoList = teachers.stream()
                .map(teacherMapper::toDto)
                .toList();

        TeachersResponse teachersResponse = new TeachersResponse(
                teacherDtoList,
                teachers.getNumber(),
                teachers.getSize(),
                teachers.getTotalElements(),
                teachers.getTotalPages(),
                teachers.isLast()
        );
        return teachersResponse;
    }

    @Override
    public TeacherResponse update(Long id, CreateTeacherRequest request) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
