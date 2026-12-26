package ru.bread.study_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.bread.study_system.model.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

}
