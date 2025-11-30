package com.cdac.sap.controller;

import com.cdac.sap.dto.ApiResponse;
import com.cdac.sap.dto.CourseDTO;
import com.cdac.sap.mapper.DtoMapper;
import com.cdac.sap.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CourseDTO>>> getCourses() {
        List<CourseDTO> courses = courseRepository.findAll().stream()
                .map(DtoMapper::toCourseDto)
                .collect(Collectors.toList());
        ApiResponse<List<CourseDTO>> body = new ApiResponse<>(HttpStatus.OK.value(), HttpStatus.OK.name(),
                "Courses fetched", courses);
        return ResponseEntity.ok(body);
    }
}



