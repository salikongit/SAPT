package com.cdac.sap.controller;

import com.cdac.sap.dto.*;
import com.cdac.sap.service.AttendanceService;
import com.cdac.sap.service.MarksService;
import com.cdac.sap.service.PerformanceService;
import com.cdac.sap.service.StudentService;
import com.cdac.sap.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@CrossOrigin
@PreAuthorize("hasRole('STUDENT')")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @Autowired
    private MarksService marksService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private PerformanceService performanceService;

    @Autowired
    private JwtUtil jwtUtil;

    private Long getCurrentStudentId(String authHeader) {
        String token = authHeader.substring(7);
        return jwtUtil.extractUserId(token);
    }

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<DashboardDTO>> getDashboard(@RequestHeader("Authorization") String authHeader) {
        Long studentId = getCurrentStudentId(authHeader);
        DashboardDTO dashboard = studentService.getDashboard(studentId);
        ApiResponse<DashboardDTO> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Dashboard data fetched", dashboard);
        return ResponseEntity.ok(body);
    }

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<StudentProfileDTO>> getProfile(@RequestHeader("Authorization") String authHeader) {
        Long studentId = getCurrentStudentId(authHeader);
        StudentProfileDTO profile = studentService.getProfile(studentId);
        ApiResponse<StudentProfileDTO> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Profile fetched", profile);
        return ResponseEntity.ok(body);
    }

    @PutMapping("/profile")
    public ResponseEntity<ApiResponse<StudentProfileDTO>> updateProfile(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody StudentProfileUpdateRequest request) {
        Long studentId = getCurrentStudentId(authHeader);
        StudentProfileDTO profile = studentService.updateProfile(studentId, request);
        ApiResponse<StudentProfileDTO> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Profile updated", profile);
        return ResponseEntity.ok(body);
    }

    @GetMapping("/marks")
    public ResponseEntity<ApiResponse<List<MarksDTO>>> getMyMarks(@RequestHeader("Authorization") String authHeader) {
        Long studentId = getCurrentStudentId(authHeader);
        List<MarksDTO> marks = marksService.getMarksByStudent(studentId);
        ApiResponse<List<MarksDTO>> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Marks fetched", marks);
        return ResponseEntity.ok(body);
    }

    @GetMapping("/attendance")
    public ResponseEntity<ApiResponse<List<AttendanceDTO>>> getMyAttendance(
            @RequestHeader("Authorization") String authHeader) {
        Long studentId = getCurrentStudentId(authHeader);
        List<AttendanceDTO> attendance = attendanceService.getAttendanceByStudent(studentId);
        ApiResponse<List<AttendanceDTO>> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Attendance fetched", attendance);
        return ResponseEntity.ok(body);
    }

    @GetMapping("/performance")
    public ResponseEntity<ApiResponse<PerformanceDTO>> getMyPerformance(
            @RequestHeader("Authorization") String authHeader) {
        Long studentId = getCurrentStudentId(authHeader);
        PerformanceDTO performance = performanceService.getStudentPerformance(studentId);
        ApiResponse<PerformanceDTO> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Performance fetched", performance);
        return ResponseEntity.ok(body);
    }
}

