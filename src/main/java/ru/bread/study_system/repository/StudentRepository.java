package ru.bread.study_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.bread.study_system.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
