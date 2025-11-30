package com.cdac.sap.controller;

import com.cdac.sap.dto.ApiResponse;
import com.cdac.sap.dto.LoginRequest;
import com.cdac.sap.dto.LoginResponse;
import com.cdac.sap.dto.StudentRegistrationRequest;
import com.cdac.sap.dto.UserDTO;
import com.cdac.sap.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserDTO>> register(@Valid @RequestBody StudentRegistrationRequest request) {
        UserDTO user = authService.registerStudent(request);
        ApiResponse<UserDTO> body = new ApiResponse<>(HttpStatus.CREATED.value(), HttpStatus.CREATED.name(),
                "Student registered successfully", user);
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        ApiResponse<LoginResponse> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Login successful", response);
        return ResponseEntity.ok(body);
    }
}
