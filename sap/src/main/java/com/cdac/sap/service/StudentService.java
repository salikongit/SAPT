package com.cdac.sap.service;

import com.cdac.sap.dto.*;
import com.cdac.sap.entities.Student;
import com.cdac.sap.entities.User;
import com.cdac.sap.exception.ConflictException;
import com.cdac.sap.exception.ResourceNotFoundException;
import com.cdac.sap.mapper.DtoMapper;
import com.cdac.sap.repository.StudentRepository;
import com.cdac.sap.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private MarksService marksService;

    @Autowired
    private PerformanceService performanceService;

    public PageResponse<UserDTO> getAllStudents(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Student> studentPage = studentRepository.findAll(pageable);

        return new PageResponse<>(
                studentPage.getContent().stream()
                        .map(student -> DtoMapper.toUserDto(student.getUser()))
                        .collect(Collectors.toList()),
                studentPage.getNumber(),
                studentPage.getSize(),
                studentPage.getTotalElements(),
                studentPage.getTotalPages()
        );
    }

    public Student getStudentById(Long studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
    }

    public DashboardDTO getDashboard(Long studentId) {
        Student student = getStudentById(studentId);
        DashboardDTO dashboard = new DashboardDTO();
        dashboard.setProfile(DtoMapper.toStudentProfile(student));
        dashboard.setAttendance(attendanceService.getAttendanceByStudent(studentId));
        dashboard.setMarks(marksService.getMarksByStudent(studentId));
        dashboard.setPerformance(performanceService.getStudentPerformance(studentId));
        return dashboard;
    }

    public StudentProfileDTO getProfile(Long studentId) {
        return DtoMapper.toStudentProfile(getStudentById(studentId));
    }

    @Transactional
    public StudentProfileDTO updateProfile(Long studentId, StudentProfileUpdateRequest request) {
        Student student = getStudentById(studentId);
        User user = student.getUser();

        if (!user.getEmail().equalsIgnoreCase(request.getEmail()) &&
                userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new ConflictException("Email already in use");
        }

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        student.setPhone(request.getPhone());
        student.setAddress(request.getAddress());

        userRepository.save(user);
        studentRepository.save(student);

        return DtoMapper.toStudentProfile(student);
    }
}
