package com.cdac.sap.repository;



import com.cdac.sap.entities.Marks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MarksRepository extends JpaRepository<Marks, Long> {
    Optional<Marks> findByStudent_StudentIdAndSubject_SubjectId(Long studentId, Long subjectId);
    List<Marks> findByStudent_StudentId(Long studentId);
    List<Marks> findBySubject_SubjectId(Long subjectId);
}
