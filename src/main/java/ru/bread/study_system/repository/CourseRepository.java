package ru.bread.study_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.bread.study_system.model.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    boolean existsByTeacherId(Long id);
}
