package com.cdac.sap.config;

import com.cdac.sap.entities.Course;
import com.cdac.sap.entities.Subject;
import com.cdac.sap.entities.User;
import com.cdac.sap.repository.CourseRepository;
import com.cdac.sap.repository.SubjectRepository;
import com.cdac.sap.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        List<Subject> subjects = seedSubjects();
        seedCourse(subjects);
        seedAdmin();
        seedTeacher();
    }

    private List<Subject> seedSubjects() {
        String[] subjects = {"OOPJ", "TOC", "CC", "SDLC", "DevOps"};
        for (String subjectName : subjects) {
            subjectRepository.findBySubjectName(subjectName)
                    .orElseGet(() -> subjectRepository.save(createSubject(subjectName)));
        }
        return subjectRepository.findAll();
    }

    private Subject createSubject(String name) {
        Subject subject = new Subject();
        subject.setSubjectName(name);
        return subject;
    }

    private void seedCourse(List<Subject> subjects) {
        courseRepository.findByCode("DAC-5SUB")
                .orElseGet(() -> {
                    Course course = new Course();
                    course.setCode("DAC-5SUB");
                    course.setName("Diploma in Advanced Computing");
                    course.setDescription("Default DAC course with 5 mandatory subjects");
                    Set<Subject> courseSubjects = subjects.stream()
                            .limit(5)
                            .collect(Collectors.toCollection(LinkedHashSet::new));
                    course.setSubjects(courseSubjects);
                    return courseRepository.save(course);
                });
    }

    private void seedAdmin() {
        User admin = userRepository.findByEmail("admin@sap.com")
                .orElseGet(() -> {
                    User u = new User();
                    u.setName("Platform Admin");
                    u.setEmail("admin@sap.com");
                    u.setPassword(passwordEncoder.encode("Admin@123"));
                    u.setRole(User.Role.ADMIN);
                    return userRepository.save(u);
                });
    }


    private void seedTeacher() {
        userRepository.findByEmail("cbarhate40@gmail.com")
                .orElseGet(() -> {
                    User teacher = new User();
                    teacher.setName("Lead Teacher");
                    teacher.setEmail("cbarhate40@gmail.com");
                    teacher.setPassword(passwordEncoder.encode("Teacher@123"));
                    teacher.setRole(User.Role.TEACHER);
                    return userRepository.save(teacher);
                });
    }
}
