package com.cdac.sap.dto;

import java.util.List;

public class DashboardDTO {

    private StudentProfileDTO profile;
    private List<AttendanceDTO> attendance;
    private List<MarksDTO> marks;
    private PerformanceDTO performance;

    public StudentProfileDTO getProfile() {
        return profile;
    }

    public void setProfile(StudentProfileDTO profile) {
        this.profile = profile;
    }

    public List<AttendanceDTO> getAttendance() {
        return attendance;
    }

    public void setAttendance(List<AttendanceDTO> attendance) {
        this.attendance = attendance;
    }

    public List<MarksDTO> getMarks() {
        return marks;
    }

    public void setMarks(List<MarksDTO> marks) {
        this.marks = marks;
    }

    public PerformanceDTO getPerformance() {
        return performance;
    }

    public void setPerformance(PerformanceDTO performance) {
        this.performance = performance;
    }
}



