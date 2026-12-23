package ru.bread.study_system.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import ru.bread.study_system.exception.LastGroupRemovalException;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "student")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student extends BaseEntity {
    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    @NotEmpty
    @Setter(AccessLevel.NONE)
    @ManyToMany
    @JoinTable(
            name = "student_group",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "group_id"))
    private Set<StudyGroup> groups = new HashSet<>();

    public void addGroup(StudyGroup group) {
        groups.add(group);
        group.getStudents().add(this);
    }

    public void removeGroup(StudyGroup group) {
        if (groups.size() == 1 && groups.contains(group)) {
            throw new LastGroupRemovalException(getId());
        }
        groups.remove(group);
        group.getStudents().remove(this);
    }
}
