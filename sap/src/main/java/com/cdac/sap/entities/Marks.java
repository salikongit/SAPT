//package com.cdac.sap.entities;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(
//        name = "marks",
//        uniqueConstraints = {
//                @UniqueConstraint(columnNames = {"student_id", "subject_id"})
//        }
//)
//public class Marks {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "marks_id")
//    private Long marksId;
//
//    @ManyToOne
//    @JoinColumn(name = "student_id", nullable = false)
//    private Student student;
//
//    @ManyToOne
//    @JoinColumn(name = "subject_id", nullable = false)
//    private Subject subject;
//
//    @Column(nullable = false)
//    private Double marks;
//
//    // ---- Constructors ----
//    public Marks() {}
//
//    public Marks(Long marksId, Student student, Subject subject, Double marks) {
//        this.marksId = marksId;
//        this.student = student;
//        this.subject = subject;
//        this.marks = marks;
//    }
//
//    // ---- Getters & Setters ----
//    public Long getMarksId() {
//        return marksId;
//    }
//
//    public void setMarksId(Long marksId) {
//        this.marksId = marksId;
//    }
//
//    public Student getStudent() {
//        return student;
//    }
//
//    public void setStudent(Student student) {
//        this.student = student;
//    }
//
//    public Subject getSubject() {
//        return subject;
//    }
//
//    public void setSubject(Subject subject) {
//        this.subject = subject;
//    }
//
//    public Double getMarks() {
//        return marks;
//    }
//
//    public void setMarks(Double marks) {
//        this.marks = marks;
//    }
//}

package com.cdac.sap.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "marks", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"student_id", "subject_id"})
})
public class Marks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "marks_id")
    private Long marksId;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    @JsonIgnore
    private Student student;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    @JsonIgnore
    private Subject subject;

    @Column(nullable = false)
    private Double marks;

    public Marks() {
    }

    public Long getMarksId() {
        return marksId;
    }

    public void setMarksId(Long marksId) {
        this.marksId = marksId;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public Double getMarks() {
        return marks;
    }

    public void setMarks(Double marks) {
        this.marks = marks;
    }

    public Marks(Long marksId, Student student, Subject subject, Double marks) {
        this.marksId = marksId;
        this.student = student;
        this.subject = subject;
        this.marks = marks;
    }
}