package com.cdac.sap.dto;

import java.time.LocalDate;
import java.util.List;

public class AttendanceSummaryDTO {

    private Long subjectId;
    private String subjectName;
    private double averageAttendance;
    private List<StudentAttendance> studentPercentages;
    private List<DailyAttendancePoint> dailyTrend;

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

    public double getAverageAttendance() {
        return averageAttendance;
    }

    public void setAverageAttendance(double averageAttendance) {
        this.averageAttendance = averageAttendance;
    }

    public List<StudentAttendance> getStudentPercentages() {
        return studentPercentages;
    }

    public void setStudentPercentages(List<StudentAttendance> studentPercentages) {
        this.studentPercentages = studentPercentages;
    }

    public List<DailyAttendancePoint> getDailyTrend() {
        return dailyTrend;
    }

    public void setDailyTrend(List<DailyAttendancePoint> dailyTrend) {
        this.dailyTrend = dailyTrend;
    }

    public static class StudentAttendance {
        private Long studentId;
        private String studentName;
        private String rollNo;
        private double percentage;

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

        public double getPercentage() {
            return percentage;
        }

        public void setPercentage(double percentage) {
            this.percentage = percentage;
        }
    }

    public static class DailyAttendancePoint {
        private LocalDate date;
        private long present;
        private long total;

        public LocalDate getDate() {
            return date;
        }

        public void setDate(LocalDate date) {
            this.date = date;
        }

        public long getPresent() {
            return present;
        }

        public void setPresent(long present) {
            this.present = present;
        }

        public long getTotal() {
            return total;
        }

        public void setTotal(long total) {
            this.total = total;
        }
    }
}



