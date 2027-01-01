package ru.bread.study_system.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "course")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Course extends BaseEntity {

    @Column(nullable = false, length = 200)
    private String name;

    @Column(columnDefinition = "text")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    @Setter(AccessLevel.NONE)
    @ManyToMany
    @JoinTable(
            name = "group_course",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "group_id"))
    private Set<StudyGroup> groups = new HashSet<>();

    public void addGroup(StudyGroup group) {
        groups.add(group);
        group.getCourses().add(this);
    }

    public void removeGroup(StudyGroup group) {
        groups.remove(group);
        group.getCourses().remove(this);
    }
}
