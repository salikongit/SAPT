//package com.cdac.sap.entities;
//
//import jakarta.persistence.*;
//
//import java.util.HashSet;
//import java.util.Set;
//
//
//
//
//
//
//import jakarta.persistence.*;
//import lombok.*;
//import java.util.Set;
//
////@Entity
////@Getter
////@Setter
////@NoArgsConstructor
////@AllArgsConstructor
////@Builder
////public class Course {
////
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    private Long courseId;
////
////    private String name;
////
////    @ManyToMany
////    @JoinTable(
////            name = "course_subjects",
////            joinColumns = @JoinColumn(name = "course_id"),
////            inverseJoinColumns = @JoinColumn(name = "subject_id")
////    )
////    private Set<Subject> subjects;
////}
//
//
//
//
//
//
//@Entity
//@Table(name = "courses")
//public class Course {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "course_id")
//    private Long courseId;
//
//    @Column(nullable = false, unique = true, length = 50)
//    private String code;
//
//    @Column(nullable = false, length = 120)
//    private String name;
//
//    @Column(length = 500)
//    private String description;
//
//    @ManyToMany(fetch = FetchType.EAGER)
//    @JoinTable(
//            name = "course_subjects",
//            joinColumns = @JoinColumn(name = "course_id"),
//            inverseJoinColumns = @JoinColumn(name = "subject_id")
//    )
//    private Set<Subject> subjects = new HashSet<>();
//
//    public Long getCourseId() {
//        return courseId;
//    }
//
//    public void setCourseId(Long courseId) {
//        this.courseId = courseId;
//    }
//
//    public String getCode() {
//        return code;
//    }
//
//    public void setCode(String code) {
//        this.code = code;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getDescription() {
//        return description;
//    }
//
//    public void setDescription(String description) {
//        this.description = description;
//    }
//
//    public Set<Subject> getSubjects() {
//        return subjects;
//    }
//
//    public void setSubjects(Set<Subject> subjects) {
//        this.subjects = subjects;
//    }
//}
//
//
//

package com.cdac.sap.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;

    @Column(nullable = false, unique = true, length = 50)
    private String code;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 500)
    private String description;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "course_subjects",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    @JsonIgnore
    private Set<Subject> subjects = new HashSet<>();

    public Course() {
    }

    public Course(Long courseId, String code, String name, String description, Set<Subject> subjects) {
        this.courseId = courseId;
        this.code = code;
        this.name = name;
        this.description = description;
        this.subjects = subjects;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(Set<Subject> subjects) {
        this.subjects = subjects;
    }
}