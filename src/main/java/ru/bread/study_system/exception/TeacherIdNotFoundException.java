package ru.bread.study_system.exception;

public class TeacherIdNotFoundException extends RuntimeException {
    public TeacherIdNotFoundException(Long id) {
        super(String.format("Учитель с %d не найден", id));
    }
}
