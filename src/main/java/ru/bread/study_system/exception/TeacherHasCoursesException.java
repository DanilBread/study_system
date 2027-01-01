package ru.bread.study_system.exception;

public class TeacherHasCoursesException extends RuntimeException {
    public TeacherHasCoursesException(Long id) {
        super(String.format("У учителя с id: %d есть курсы", id));
    }
}
