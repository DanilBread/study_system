package ru.bread.study_system.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Setter;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.AccessLevel;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "study_group")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StudyGroup extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Setter(AccessLevel.NONE)
    @ManyToMany(mappedBy = "groups")
    private Set<Student> students = new HashSet<>();

    @Setter(AccessLevel.NONE)
    @ManyToMany(mappedBy = "groups")
    private Set<Course> courses = new HashSet<>();
}
