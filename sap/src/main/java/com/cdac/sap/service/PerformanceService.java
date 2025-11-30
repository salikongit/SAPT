package com.cdac.sap.service;

import com.cdac.sap.dto.PerformanceDTO;
import com.cdac.sap.entities.Student;
import com.cdac.sap.exception.ResourceNotFoundException;
import com.cdac.sap.repository.MarksRepository;
import com.cdac.sap.repository.StudentRepository;
import com.cdac.sap.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PerformanceService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private MarksRepository marksRepository;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private SubjectRepository subjectRepository;

    public PerformanceDTO getStudentPerformance(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        PerformanceDTO performance = new PerformanceDTO();
        performance.setStudentId(student.getStudentId());
        performance.setStudentName(student.getUser().getName());
        performance.setRollNo(student.getRollNo());

        List<PerformanceDTO.SubjectPerformance> subjectPerformances = subjectRepository.findAll().stream()
                .map(subject -> {
                    PerformanceDTO.SubjectPerformance sp = new PerformanceDTO.SubjectPerformance();
                    sp.setSubjectName(subject.getSubjectName());

                    marksRepository.findByStudent_StudentIdAndSubject_SubjectId(
                                    studentId, subject.getSubjectId())
                            .ifPresent(marks -> sp.setMarks(marks.getMarks()));

                    double attendancePct = attendanceService.calculateAttendancePercentage(
                            studentId, subject.getSubjectId());
                    sp.setAttendancePercentage(attendancePct);

                    return sp;
                })
                .collect(Collectors.toList());

        performance.setSubjectPerformances(subjectPerformances);

        double avgMarks = subjectPerformances.stream()
                .filter(sp -> sp.getMarks() != null)
                .mapToDouble(PerformanceDTO.SubjectPerformance::getMarks)
                .average()
                .orElse(0.0);

        double avgAttendance = subjectPerformances.stream()
                .mapToDouble(PerformanceDTO.SubjectPerformance::getAttendancePercentage)
                .average()
                .orElse(0.0);

        performance.setAverageMarks(avgMarks);
        performance.setAttendancePercentage(avgAttendance);
        performance.setOverallScore((avgMarks * 0.7) + (avgAttendance * 0.3));

        return performance;
    }

    public List<PerformanceDTO> getAllStudentPerformance() {
        return studentRepository.findAll().stream()
                .map(student -> getStudentPerformance(student.getStudentId()))
                .collect(Collectors.toList());
    }
}
