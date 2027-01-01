package ru.bread.study_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.bread.study_system.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
