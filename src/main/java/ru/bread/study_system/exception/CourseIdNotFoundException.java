package ru.bread.study_system.exception;

public class CourseIdNotFoundException extends RuntimeException {
    public CourseIdNotFoundException(Long id) {
        super(String.format("Курс с id: %d не найден", id));
    }
}
