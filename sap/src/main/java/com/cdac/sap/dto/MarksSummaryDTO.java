package com.cdac.sap.dto;

import java.util.List;

public class MarksSummaryDTO {

    private Long subjectId;
    private String subjectName;
    private double averageMarks;
    private double highestMarks;
    private double lowestMarks;
    private List<MarksPoint> marksTrend;

    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public double getAverageMarks() {
        return averageMarks;
    }

    public void setAverageMarks(double averageMarks) {
        this.averageMarks = averageMarks;
    }

    public double getHighestMarks() {
        return highestMarks;
    }

    public void setHighestMarks(double highestMarks) {
        this.highestMarks = highestMarks;
    }

    public double getLowestMarks() {
        return lowestMarks;
    }

    public void setLowestMarks(double lowestMarks) {
        this.lowestMarks = lowestMarks;
    }

    public List<MarksPoint> getMarksTrend() {
        return marksTrend;
    }

    public void setMarksTrend(List<MarksPoint> marksTrend) {
        this.marksTrend = marksTrend;
    }

    public static class MarksPoint {
        private Long studentId;
        private String studentName;
        private String rollNo;
        private double marks;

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

        public double getMarks() {
            return marks;
        }

        public void setMarks(double marks) {
            this.marks = marks;
        }
    }
}



