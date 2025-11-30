package com.cdac.sap.repository;



import com.cdac.sap.entities.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

//@Repository
//public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
//    List<Attendance> findByStudent_StudentIdAndSubject_SubjectId(Long studentId, Long subjectId);
//    List<Attendance> findByStudent_StudentId(Long studentId);
//    List<Attendance> findByStudent_StudentIdAndSubject_SubjectIdAndDate(Long studentId, Long subjectId, LocalDate date);
//}

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByStudent_StudentIdAndSubject_SubjectId(Long studentId, Long subjectId);
    List<Attendance> findByStudent_StudentId(Long studentId);

    List<Attendance> findBySubject_SubjectId(Long subjectId);

    Optional<Attendance> findByStudent_StudentIdAndSubject_SubjectIdAndDate(
            Long studentId,
            Long subjectId,
            LocalDate date
    );
}