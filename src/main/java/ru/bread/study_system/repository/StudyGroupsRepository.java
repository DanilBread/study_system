package ru.bread.study_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.bread.study_system.model.StudyGroup;

@Repository
public interface StudyGroupsRepository extends JpaRepository<StudyGroup, Long> {

    boolean existsByName(String name);

    boolean existsByNameAndIdNot(String name, Long id);

    @Query("""
            select count(s) > 0 from Student s
            join s.groups g 
            where g.id = :groupId and size(s.group) = 1
            """)
    boolean hasStudentsWithOnlyThisGroup(@Param("groupId") Long groupId);
}
