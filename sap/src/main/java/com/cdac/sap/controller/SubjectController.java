package com.cdac.sap.controller;

import com.cdac.sap.dto.ApiResponse;
import com.cdac.sap.entities.Subject;
import com.cdac.sap.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin
public class SubjectController {
    @Autowired
    private SubjectRepository subjectRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Subject>>> getAllSubjects() {
        List<Subject> subjects = subjectRepository.findAll();
        ApiResponse<List<Subject>> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Subjects fetched", subjects);
        return ResponseEntity.ok(body);
    }
}
