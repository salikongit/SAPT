package com.cdac.sap.mapper;

import com.cdac.sap.dto.*;
import com.cdac.sap.entities.*;

import java.util.stream.Collectors;

public final class DtoMapper {

    private DtoMapper() {
    }

    public static UserDTO toUserDto(User user) {
        UserDTO dto = new UserDTO();
        dto.setUserId(user.getUserId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole().name());
        if (user.getStudent() != null) {
            dto.setRollNo(user.getStudent().getRollNo());
        }
        return dto;
    }

    public static StudentProfileDTO toStudentProfile(Student student) {
        StudentProfileDTO dto = new StudentProfileDTO();
        dto.setStudentId(student.getStudentId());
        dto.setUserId(student.getUser().getUserId());
        dto.setName(student.getUser().getName());
        dto.setEmail(student.getUser().getEmail());
        dto.setRollNo(student.getRollNo());
        dto.setPhone(student.getPhone());
        dto.setAddress(student.getAddress());
        if (student.getCourse() != null) {
            dto.setCourseCode(student.getCourse().getCode());
            dto.setCourseName(student.getCourse().getName());
        }
        return dto;
    }

    public static CourseDTO toCourseDto(Course course) {
        CourseDTO dto = new CourseDTO();
        dto.setCourseId(course.getCourseId());
        dto.setCode(course.getCode());
        dto.setName(course.getName());
        dto.setDescription(course.getDescription());
        dto.setSubjects(
                course.getSubjects().stream()
                        .map(Subject::getSubjectName)
                        .collect(Collectors.toSet())
        );
        return dto;
    }

    public static MarksDTO toMarksDto(Marks marks) {
        MarksDTO dto = new MarksDTO();
        dto.setMarksId(marks.getMarksId());
        dto.setStudentId(marks.getStudent().getStudentId());
        dto.setStudentName(marks.getStudent().getUser().getName());
        dto.setRollNo(marks.getStudent().getRollNo());
        dto.setSubjectId(marks.getSubject().getSubjectId());
        dto.setSubjectName(marks.getSubject().getSubjectName());
        dto.setMarks(marks.getMarks());
        return dto;
    }

    public static AttendanceDTO toAttendanceDto(Attendance attendance) {
        AttendanceDTO dto = new AttendanceDTO();
        dto.setAttendanceId(attendance.getAttendanceId());
        dto.setStudentId(attendance.getStudent().getStudentId());
        dto.setStudentName(attendance.getStudent().getUser().getName());
        dto.setRollNo(attendance.getStudent().getRollNo());
        dto.setSubjectId(attendance.getSubject().getSubjectId());
        dto.setSubjectName(attendance.getSubject().getSubjectName());
        dto.setDate(attendance.getDate());
        dto.setStatus(attendance.getStatus().name());
        return dto;
    }
}



