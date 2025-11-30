package com.cdac.sap.dto;

import lombok.Data;

import java.util.List;

@Data
public class PerformanceDTO {
    private Long studentId;
    private String studentName;
    private String rollNo;

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public List<SubjectPerformance> getSubjectPerformances() {
        return subjectPerformances;
    }

    public void setSubjectPerformances(List<SubjectPerformance> subjectPerformances) {
        this.subjectPerformances = subjectPerformances;
    }

    public Double getOverallScore() {
        return overallScore;
    }

    public void setOverallScore(Double overallScore) {
        this.overallScore = overallScore;
    }

    public Double getAverageMarks() {
        return averageMarks;
    }

    public void setAverageMarks(Double averageMarks) {
        this.averageMarks = averageMarks;
    }

    public Double getAttendancePercentage() {
        return attendancePercentage;
    }

    public void setAttendancePercentage(Double attendancePercentage) {
        this.attendancePercentage = attendancePercentage;
    }

    private List<SubjectPerformance> subjectPerformances;
    private Double overallScore;
    private Double averageMarks;
    private Double attendancePercentage;

    @Data
    public static class SubjectPerformance {
        private String subjectName;
        private Double marks;

        public String getSubjectName() {
            return subjectName;
        }

        public void setSubjectName(String subjectName) {
            this.subjectName = subjectName;
        }

        public Double getMarks() {
            return marks;
        }

        public void setMarks(Double marks) {
            this.marks = marks;
        }

        public Double getAttendancePercentage() {
            return attendancePercentage;
        }

        public void setAttendancePercentage(Double attendancePercentage) {
            this.attendancePercentage = attendancePercentage;
        }

        private Double attendancePercentage;
    }
}
