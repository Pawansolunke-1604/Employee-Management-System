package com.ems.ems.dto;

import com.ems.ems.enums.LeaveDuration;
import com.ems.ems.enums.LeaveType;

import java.time.LocalDate;

public class LeaveRequestDTO {

//    private Long employeeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private LeaveType leaveType;
    private LeaveDuration duration;
    private String reason;

    // GETTERS

//    public Long getEmployeeId() {
//        return employeeId;
//    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public LeaveType getLeaveType() {
        return leaveType;
    }

    public LeaveDuration getDuration() {
        return duration;
    }

    public String getReason() {
        return reason;
    }

    // SETTERS

//    public void setEmployeeId(Long employeeId) {
//        this.employeeId = employeeId;
//    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setLeaveType(LeaveType leaveType) {
        this.leaveType = leaveType;
    }

    public void setDuration(LeaveDuration duration) {
        this.duration = duration;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}