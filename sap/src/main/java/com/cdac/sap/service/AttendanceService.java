package com.cdac.sap.service;

import com.cdac.sap.dto.AttendanceDTO;
import com.cdac.sap.dto.AttendanceSummaryDTO;
import com.cdac.sap.entities.Attendance;
import com.cdac.sap.entities.Student;
import com.cdac.sap.entities.Subject;
import com.cdac.sap.exception.ResourceNotFoundException;
import com.cdac.sap.mapper.DtoMapper;
import com.cdac.sap.repository.AttendanceRepository;
import com.cdac.sap.repository.StudentRepository;
import com.cdac.sap.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AttendanceService {
    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Transactional
    public AttendanceDTO addAttendance(Long studentId, Long subjectId, LocalDate date, Attendance.Status status) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));

        Attendance attendance = attendanceRepository
                .findByStudent_StudentIdAndSubject_SubjectIdAndDate(studentId, subjectId, date)
                .orElse(new Attendance());

        attendance.setStudent(student);
        attendance.setSubject(subject);
        attendance.setDate(date);
        attendance.setStatus(status);

        attendance = attendanceRepository.save(attendance);
        return DtoMapper.toAttendanceDto(attendance);
    }

    public List<AttendanceDTO> getAttendanceByStudent(Long studentId) {
        return attendanceRepository.findByStudent_StudentId(studentId).stream()
                .map(DtoMapper::toAttendanceDto)
                .collect(Collectors.toList());
    }

    public List<AttendanceDTO> getAttendanceByStudentAndSubject(Long studentId, Long subjectId) {
        return attendanceRepository.findByStudent_StudentIdAndSubject_SubjectId(studentId, subjectId).stream()
                .map(DtoMapper::toAttendanceDto)
                .collect(Collectors.toList());
    }

    public double calculateAttendancePercentage(Long studentId, Long subjectId) {
        List<Attendance> attendanceList = attendanceRepository
                .findByStudent_StudentIdAndSubject_SubjectId(studentId, subjectId);
        if (attendanceList.isEmpty()) {
            return 0.0;
        }
        long present = attendanceList.stream()
                .filter(a -> a.getStatus() == Attendance.Status.P)
                .count();
        return (present * 100.0) / attendanceList.size();
    }

    public AttendanceSummaryDTO getSubjectSummary(Long subjectId) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));
        List<Attendance> records = attendanceRepository.findBySubject_SubjectId(subjectId);

        AttendanceSummaryDTO dto = new AttendanceSummaryDTO();
        dto.setSubjectId(subject.getSubjectId());
        dto.setSubjectName(subject.getSubjectName());
        dto.setStudentPercentages(buildStudentPercentages(records));
        dto.setAverageAttendance(calculateAverage(dto.getStudentPercentages()));
        dto.setDailyTrend(buildDailyTrend(records));
        return dto;
    }

    private List<AttendanceSummaryDTO.StudentAttendance> buildStudentPercentages(List<Attendance> records) {
        Map<Student, List<Attendance>> grouped = records.stream()
                .collect(Collectors.groupingBy(Attendance::getStudent));

        return grouped.entrySet().stream()
                .map(entry -> {
                    long total = entry.getValue().size();
                    long present = entry.getValue().stream()
                            .filter(a -> a.getStatus() == Attendance.Status.P)
                            .count();
                    AttendanceSummaryDTO.StudentAttendance att = new AttendanceSummaryDTO.StudentAttendance();
                    att.setStudentId(entry.getKey().getStudentId());
                    att.setStudentName(entry.getKey().getUser().getName());
                    att.setRollNo(entry.getKey().getRollNo());
                    att.setPercentage(total == 0 ? 0.0 : (present * 100.0) / total);
                    return att;
                })
                .collect(Collectors.toList());
    }

    private double calculateAverage(List<AttendanceSummaryDTO.StudentAttendance> students) {
        return students.stream()
                .mapToDouble(AttendanceSummaryDTO.StudentAttendance::getPercentage)
                .average()
                .orElse(0.0);
    }

    private List<AttendanceSummaryDTO.DailyAttendancePoint> buildDailyTrend(List<Attendance> records) {
        Map<LocalDate, List<Attendance>> daily = records.stream()
                .collect(Collectors.groupingBy(Attendance::getDate));

        return daily.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(entry -> {
                    AttendanceSummaryDTO.DailyAttendancePoint point = new AttendanceSummaryDTO.DailyAttendancePoint();
                    point.setDate(entry.getKey());
                    point.setTotal(entry.getValue().size());
                    point.setPresent(entry.getValue().stream()
                            .filter(a -> a.getStatus() == Attendance.Status.P)
                            .count());
                    return point;
                })
                .collect(Collectors.toList());
    }
}
