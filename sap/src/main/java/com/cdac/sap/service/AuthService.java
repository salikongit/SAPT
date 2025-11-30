//package com.cdac.sap.service;
//
//
//import com.cdac.sap.dto.LoginRequest;
//import com.cdac.sap.dto.LoginResponse;
//import com.cdac.sap.entities.User;
//import com.cdac.sap.repository.UserRepository;
//import com.cdac.sap.util.JwtUtil;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//
//@Service
//public class AuthService {
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    public LoginResponse login(LoginRequest request) {
//
//        User user = userRepository.findByEmail(request.getEmail())
//                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
//
//        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//            throw new RuntimeException("Invalid email or password");
//        }
//
//        String token = jwtUtil.generateToken(
//                user.getUserId(),
//                user.getEmail(),
//                user.getRole().name()
//        );
//
//        LoginResponse response = new LoginResponse();
//        response.setToken(token);
//        response.setUserId(user.getUserId());
//        response.setName(user.getName());
//        response.setRole(user.getRole().name());
//
//        return response;
//    }
//
//}
//

package com.cdac.sap.service;

import com.cdac.sap.dto.LoginRequest;
import com.cdac.sap.dto.LoginResponse;
import com.cdac.sap.dto.StudentRegistrationRequest;
import com.cdac.sap.dto.UserDTO;
import com.cdac.sap.entities.Course;
import com.cdac.sap.entities.Student;
import com.cdac.sap.entities.User;
import com.cdac.sap.exception.BadRequestException;
import com.cdac.sap.exception.ConflictException;
import com.cdac.sap.exception.ResourceNotFoundException;
import com.cdac.sap.mapper.DtoMapper;
import com.cdac.sap.repository.CourseRepository;
import com.cdac.sap.repository.StudentRepository;
import com.cdac.sap.repository.UserRepository;
import com.cdac.sap.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Transactional
    public UserDTO registerStudent(StudentRegistrationRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent())
            throw new ConflictException("Email already exists");

        if (studentRepository.findByRollNo(request.getRollNo()).isPresent())
            throw new ConflictException("Roll number already exists");

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(User.Role.STUDENT);

        Student student = new Student();
        student.setUser(user);
        student.setRollNo(request.getRollNo());
        student.setCourse(course);
        student.setPhone(request.getPhone());
        student.setAddress(request.getAddress());

        user.setStudent(student);

        userRepository.save(user);
        studentRepository.save(student);

        return DtoMapper.toUserDto(user);
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadRequestException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(
                user.getUserId(),
                user.getEmail(),
                user.getRole().name());

        return new LoginResponse(
                token,
                user.getUserId(),
                user.getName(),
                user.getRole().name());
    }
}
