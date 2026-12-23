package ru.bread.study_system.exception;

public class LastGroupRemovalException extends RuntimeException {
    public LastGroupRemovalException(Long studentId) {
        super(String.format("Студент с id: %d должен состоять минимум в одной группе", studentId));
    }
}
