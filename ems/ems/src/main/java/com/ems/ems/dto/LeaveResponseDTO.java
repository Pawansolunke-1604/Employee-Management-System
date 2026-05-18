package com.ems.ems.dto;

import com.ems.ems.enums.LeaveDuration;
import com.ems.ems.enums.LeaveStatus;
import com.ems.ems.enums.LeaveType;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class LeaveResponseDTO {

    private Long id;
    private Long employeeId;

    private LocalDate startDate;
    private LocalDate endDate;

    private LeaveType leaveType;
    private LeaveDuration duration;

    private String reason;

    private LeaveStatus status;

    private LocalDateTime appliedAt;

    private String adminComment;

    // GETTERS

    public Long getId() {
        return id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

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

    public LeaveStatus getStatus() {
        return status;
    }

    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }

    public String getAdminComment() {
        return adminComment;
    }

    // SETTERS

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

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

    public void setStatus(LeaveStatus status) {
        this.status = status;
    }

    public void setAppliedAt(LocalDateTime appliedAt) {
        this.appliedAt = appliedAt;
    }

    public void setAdminComment(String adminComment) {
        this.adminComment = adminComment;
    }
}