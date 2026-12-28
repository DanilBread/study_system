package ru.bread.study_system.exception;

public class StudyGroupIdNotFoundException extends RuntimeException {
    public StudyGroupIdNotFoundException(Long id) {
        super(String.format("Учебная группа с id: %d не найдена", id));
    }
}
