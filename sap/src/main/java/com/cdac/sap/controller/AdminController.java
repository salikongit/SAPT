package com.cdac.sap.controller;

import com.cdac.sap.dto.*;
import com.cdac.sap.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    @Autowired
    private UserService userService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private MarksService marksService;

    @Autowired
    private PerformanceService performanceService;

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<PageResponse<UserDTO>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<UserDTO> response = userService.getAllUsers(page, size);
        ApiResponse<PageResponse<UserDTO>> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Users fetched", response);
        return ResponseEntity.ok(body);
    }

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<PageResponse<UserDTO>>> getStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<UserDTO> response = studentService.getAllStudents(page, size);
        ApiResponse<PageResponse<UserDTO>> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Students fetched", response);
        return ResponseEntity.ok(body);
    }

    @GetMapping("/attendance/subjects/{subjectId}")
    public ResponseEntity<ApiResponse<AttendanceSummaryDTO>> getAttendanceSummary(@PathVariable Long subjectId) {
        AttendanceSummaryDTO summary = attendanceService.getSubjectSummary(subjectId);
        ApiResponse<AttendanceSummaryDTO> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Attendance summary fetched", summary);
        return ResponseEntity.ok(body);
    }

    @GetMapping("/marks/subjects/{subjectId}")
    public ResponseEntity<ApiResponse<MarksSummaryDTO>> getMarksSummary(@PathVariable Long subjectId) {
        MarksSummaryDTO summary = marksService.getSubjectSummary(subjectId);
        ApiResponse<MarksSummaryDTO> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Marks summary fetched", summary);
        return ResponseEntity.ok(body);
    }

    @GetMapping("/performance")
    public ResponseEntity<ApiResponse<List<PerformanceDTO>>> getOverallPerformance() {
        List<PerformanceDTO> performances = performanceService.getAllStudentPerformance();
        ApiResponse<List<PerformanceDTO>> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Performance data fetched", performances);
        return ResponseEntity.ok(body);
    }
}

