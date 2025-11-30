package com.cdac.sap.controller;

import com.cdac.sap.dto.*;
import com.cdac.sap.entities.Attendance;
import com.cdac.sap.entities.Student;
import com.cdac.sap.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/teacher")
@CrossOrigin
@PreAuthorize("hasRole('TEACHER')")
public class TeacherController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private MarksService marksService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private PerformanceService performanceService;

    @Autowired
    private AwsService awsService;

    // ========================= STUDENT ENDPOINTS =========================

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<PageResponse<UserDTO>>> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<UserDTO> response = studentService.getAllStudents(page, size);
        ApiResponse<PageResponse<UserDTO>> body = new ApiResponse<>(
                HttpStatus.OK.value(),
                HttpStatus.OK.name(),
                "Students fetched successfully",
                response
        );
        return ResponseEntity.ok(body);
    }

    @GetMapping("/students/{studentId}/performance")
    public ResponseEntity<ApiResponse<PerformanceDTO>> getStudentPerformance(@PathVariable Long studentId) {
        PerformanceDTO performance = performanceService.getStudentPerformance(studentId);
        ApiResponse<PerformanceDTO> body = new ApiResponse<>(
                HttpStatus.OK.value(),
                HttpStatus.OK.name(),
                "Performance fetched successfully",
                performance
        );
        return ResponseEntity.ok(body);
    }

    @PostMapping("/students/{studentId}/generate-report")
    public ResponseEntity<ApiResponse<Map<String, String>>> generateReport(@PathVariable Long studentId) {

        System.out.println("---- DEBUG START ----");

        try {
            System.out.println("DEBUG: Getting performance...");
            PerformanceDTO performance = performanceService.getStudentPerformance(studentId);

            System.out.println("DEBUG: Getting student...");
            Student s = studentService.getStudentById(studentId);

            System.out.println("DEBUG: Student object = " + s);
            System.out.println("DEBUG: User object = " + s.getUser());
            System.out.println("DEBUG: User email = " + (s.getUser() != null ? s.getUser().getEmail() : null));

            String studentEmail = s.getUser().getEmail();

            System.out.println("DEBUG: Calling AWS service...");
            String pdfUrl = awsService.generateAndSendReport(studentId, performance, studentEmail);

            System.out.println("DEBUG: PDF URL = " + pdfUrl);

            ApiResponse<Map<String, String>> body = new ApiResponse<>(
                    HttpStatus.OK.value(),
                    HttpStatus.OK.name(),
                    "Report generated and emailed",
                    Map.of("pdfUrl", pdfUrl)
            );

            System.out.println("---- DEBUG END ----");

            return ResponseEntity.ok(body);

        } catch (Exception e) {
            e.printStackTrace();   // <-- THIS will show exact NPE line
            throw e;
        }
    }

    @PostMapping("/marks")
    public ResponseEntity<ApiResponse<MarksDTO>> addMarks(@Valid @RequestBody MarksUpsertRequest request) {
        MarksDTO result = marksService.addOrUpdateMarks(
                request.getStudentId(), request.getSubjectId(), request.getMarks());
        return buildMarksResponse(result, "Marks recorded successfully");
    }

    @PutMapping("/marks")
    public ResponseEntity<ApiResponse<MarksDTO>> updateMarks(@Valid @RequestBody MarksUpsertRequest request) {
        MarksDTO result = marksService.addOrUpdateMarks(
                request.getStudentId(), request.getSubjectId(), request.getMarks());
        return buildMarksResponse(result, "Marks updated successfully");
    }

    @DeleteMapping("/marks")
    public ResponseEntity<ApiResponse<Void>> deleteMarks(@RequestParam Long studentId,
                                                         @RequestParam Long subjectId) {
        marksService.deleteMarks(studentId, subjectId);
        ApiResponse<Void> body = new ApiResponse<>(
                HttpStatus.OK.value(),
                HttpStatus.OK.name(),
                "Marks removed successfully",
                null
        );
        return ResponseEntity.ok(body);
    }

    @GetMapping("/marks/students/{studentId}")
    public ResponseEntity<ApiResponse<List<MarksDTO>>> getStudentMarks(@PathVariable Long studentId) {
        List<MarksDTO> marks = marksService.getMarksByStudent(studentId);
        ApiResponse<List<MarksDTO>> body = new ApiResponse<>(
                HttpStatus.OK.value(),
                HttpStatus.OK.name(),
                "Marks fetched successfully",
                marks
        );
        return ResponseEntity.ok(body);
    }

    // ========================= ATTENDANCE ENDPOINTS =========================

    @PostMapping("/attendance")
    public ResponseEntity<ApiResponse<AttendanceDTO>> addAttendance(@Valid @RequestBody AttendanceRequest request) {
        Attendance.Status status = Attendance.Status.valueOf(request.getStatus().toUpperCase());
        AttendanceDTO result = attendanceService.addAttendance(
                request.getStudentId(), request.getSubjectId(), request.getDate(), status);
        ApiResponse<AttendanceDTO> body = new ApiResponse<>(
                HttpStatus.OK.value(),
                HttpStatus.OK.name(),
                "Attendance recorded successfully",
                result
        );
        return ResponseEntity.ok(body);
    }

    @GetMapping("/attendance/students/{studentId}")
    public ResponseEntity<ApiResponse<List<AttendanceDTO>>> getStudentAttendance(@PathVariable Long studentId) {
        List<AttendanceDTO> attendance = attendanceService.getAttendanceByStudent(studentId);
        ApiResponse<List<AttendanceDTO>> body = new ApiResponse<>(
                HttpStatus.OK.value(),
                HttpStatus.OK.name(),
                "Attendance fetched successfully",
                attendance
        );
        return ResponseEntity.ok(body);
    }

    @GetMapping("/attendance/students/{studentId}/subjects/{subjectId}/percentage")
    public ResponseEntity<ApiResponse<Double>> getAttendancePercentage(@PathVariable Long studentId,
                                                                       @PathVariable Long subjectId) {
        double percentage = attendanceService.calculateAttendancePercentage(studentId, subjectId);
        ApiResponse<Double> body = new ApiResponse<>(
                HttpStatus.OK.value(),
                HttpStatus.OK.name(),
                "Attendance percentage calculated successfully",
                percentage
        );
        return ResponseEntity.ok(body);
    }

    // ========================= PRIVATE METHODS =========================

    private ResponseEntity<ApiResponse<MarksDTO>> buildMarksResponse(MarksDTO marks, String message) {
        ApiResponse<MarksDTO> body = new ApiResponse<>(
                HttpStatus.OK.value(),
                HttpStatus.OK.name(),
                message,
                marks
        );
        return ResponseEntity.ok(body);
    }
}
