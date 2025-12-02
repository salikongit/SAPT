//package com.cdac.sap.entities;
//
//import jakarta.persistence.*;
//
//import java.util.List;
//
//@Entity
//@Table(name = "students", indexes = {
//        @Index(name = "idx_students_roll_no", columnList = "roll_no", unique = true),
//        @Index(name = "idx_students_course", columnList = "course_id")
//})
//public class Student {
//
//    @Id
//    @Column(name = "student_id")
//    private Long studentId;
//
//    @OneToOne(fetch = FetchType.LAZY, optional = false)
//    @MapsId
//    @JoinColumn(name = "student_id", referencedColumnName = "user_id", foreignKey = @ForeignKey(name = "fk_students_user"))
//    private User user;
//
//    @Column(name = "roll_no", nullable = false, unique = true, length = 20)
//    private String rollNo;
//
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "course_id", nullable = false, foreignKey = @ForeignKey(name = "fk_students_course"))
//    private Course course;
//
//    @Column(length = 15)
//    private String phone;
//
//    @Column(length = 255)
//    private String address;
//
//    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<Marks> marks;
//
//    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<Attendance> attendance;
//
//    public Long getStudentId() {
//        return studentId;
//    }
//
//    public void setStudentId(Long studentId) {
//        this.studentId = studentId;
//    }
//
//    public User getUser() {
//        return user;
//    }
//
//    public void setUser(User user) {
//        this.user = user;
//    }
//
//    public String getRollNo() {
//        return rollNo;
//    }
//
//    public void setRollNo(String rollNo) {
//        this.rollNo = rollNo;
//    }
//
//    public Course getCourse() {
//        return course;
//    }
//
//    public void setCourse(Course course) {
//        this.course = course;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }
//
//    public List<Marks> getMarks() {
//        return marks;
//    }
//
//    public void setMarks(List<Marks> marks) {
//        this.marks = marks;
//    }
//
//    public List<Attendance> getAttendance() {
//        return attendance;
//    }
//
//    public void setAttendance(List<Attendance> attendance) {
//        this.attendance = attendance;
//    }
//}



package com.cdac.sap.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @Column(name = "student_id")
    private Long studentId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "student_id", referencedColumnName = "user_id")
    @JsonBackReference
    private User user;

    @Column(nullable = false, unique = true, length = 20)
    private String rollNo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id")
    @JsonIgnore
    private Course course;

    @Column(length = 15)
    private String phone;

    @Column(length = 255)
    private String address;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Marks> marks;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Attendance> attendance;

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Marks> getMarks() {
        return marks;
    }

    public void setMarks(List<Marks> marks) {
        this.marks = marks;
    }

    public List<Attendance> getAttendance() {
        return attendance;
    }

    public void setAttendance(List<Attendance> attendance) {
        this.attendance = attendance;
    }

    public Student() {
    }

    public Student(Long studentId, User user, String rollNo, Course course, String phone, String address, List<Marks> marks, List<Attendance> attendance) {
        this.studentId = studentId;
        this.user = user;
        this.rollNo = rollNo;
        this.course = course;
        this.phone = phone;
        this.address = address;
        this.marks = marks;
        this.attendance = attendance;
    }
}