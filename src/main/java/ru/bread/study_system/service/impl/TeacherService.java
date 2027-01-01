package ru.bread.study_system.service.impl;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ru.bread.study_system.dto.request.CreateTeacherRequest;
import ru.bread.study_system.dto.response.PageResponse;
import ru.bread.study_system.dto.response.TeacherDto;
import ru.bread.study_system.exception.TeacherHasCoursesException;
import ru.bread.study_system.exception.TeacherIdNotFoundException;
import ru.bread.study_system.mapper.TeacherMapper;
import ru.bread.study_system.model.Teacher;
import ru.bread.study_system.repository.CourseRepository;
import ru.bread.study_system.repository.TeacherRepository;
import ru.bread.study_system.service.CrudService;
import ru.bread.study_system.utils.PageableFactory;

@Service
public class TeacherService implements CrudService<Long, CreateTeacherRequest,
        CreateTeacherRequest, TeacherDto> {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;
    private final CourseRepository courseRepository;

    public TeacherService(TeacherRepository teacherRepository, TeacherMapper teacherMapper,
                          CourseRepository courseRepository) {
        this.teacherRepository = teacherRepository;
        this.teacherMapper = teacherMapper;
        this.courseRepository = courseRepository;
    }

    @Override
    public TeacherDto create(CreateTeacherRequest request) {
        Teacher saved = teacherRepository.save(teacherMapper.toEntity(request));
        return teacherMapper.toDto(saved);
    }

    @Override
    public TeacherDto getById(Long id) {
        return teacherRepository.findById(id)
                .map(teacherMapper::toDto)
                .orElseThrow(() -> new TeacherIdNotFoundException(id));
    }

    @Override
    public PageResponse<TeacherDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir) {
        Pageable pageable = PageableFactory.of(pageNo, pageSize, sortBy, sortDir);
        return PageResponse.from(
                teacherRepository.findAll(pageable).map(teacherMapper::toDto)
        );
    }

    @Override
    @Transactional
    public TeacherDto update(Long id, CreateTeacherRequest request) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new TeacherIdNotFoundException(id));

        teacher.setFirstName(request.firstName());
        teacher.setLastName(request.lastName());

        return teacherMapper.toDto(teacher);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new TeacherIdNotFoundException(id));

        if (courseRepository.existsByTeacherId(id)) {
            throw new TeacherHasCoursesException(id);
        }

        teacherRepository.delete(teacher);
    }
}
