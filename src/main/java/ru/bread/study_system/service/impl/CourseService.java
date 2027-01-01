package ru.bread.study_system.service.impl;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ru.bread.study_system.dto.request.CreateCourseRequest;
import ru.bread.study_system.dto.response.CourseDto;
import ru.bread.study_system.dto.response.PageResponse;
import ru.bread.study_system.exception.CourseIdNotFoundException;
import ru.bread.study_system.exception.TeacherIdNotFoundException;
import ru.bread.study_system.mapper.CourseMapper;
import ru.bread.study_system.model.Course;
import ru.bread.study_system.model.Teacher;
import ru.bread.study_system.repository.CourseRepository;
import ru.bread.study_system.repository.TeacherRepository;
import ru.bread.study_system.service.CrudService;
import ru.bread.study_system.utils.PageableFactory;

@Service
public class CourseService implements CrudService<Long, CreateCourseRequest,
        CreateCourseRequest, CourseDto> {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final TeacherRepository teacherRepository;


    public CourseService(CourseRepository courseRepository, CourseMapper courseMapper,
                         TeacherRepository teacherRepository) {
        this.courseMapper = courseMapper;
        this.courseRepository = courseRepository;
        this.teacherRepository = teacherRepository;
    }

    @Override
    @Transactional
    public CourseDto create(CreateCourseRequest request) {
        Teacher teacher = teacherRepository.findById(request.teacherId())
                .orElseThrow(() -> new TeacherIdNotFoundException(request.teacherId()));
        Course course = courseMapper.toEntity(request);
        course.setTeacher(teacher);

        return courseMapper.toDto(course);
    }

    @Override
    public CourseDto getById(Long id) {
        return courseRepository.findById(id)
                .map(courseMapper::toDto)
                .orElseThrow(() -> new CourseIdNotFoundException(id));
    }

    @Override
    @Transactional
    public PageResponse<CourseDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir) {
        Pageable pageable = PageableFactory.of(pageNo, pageSize, sortBy, sortDir);
        return PageResponse.from(
                courseRepository.findAll(pageable).map(courseMapper::toDto)
        );
    }

    @Override
    @Transactional
    public CourseDto update(Long id, CreateCourseRequest request) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseIdNotFoundException(id));

        Teacher teacher = teacherRepository.findById(request.teacherId())
                .orElseThrow(() -> new TeacherIdNotFoundException(request.teacherId()));

        courseMapper.update(request, course);
        course.setTeacher(teacher);

        return courseMapper.toDto(course);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseIdNotFoundException(id));
        courseRepository.delete(course);
    }
}
