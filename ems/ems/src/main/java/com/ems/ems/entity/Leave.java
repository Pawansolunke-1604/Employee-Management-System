package com.ems.ems.entity;

import com.ems.ems.enums.LeaveDuration;
import com.ems.ems.enums.LeaveStatus;
import com.ems.ems.enums.LeaveType;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name ="leaves")
public class Leave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // relation with employee
    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private LeaveType leaveType;

    @Enumerated(EnumType.STRING)
    private LeaveStatus status = LeaveStatus.PENDING;

    @Enumerated(EnumType.STRING)
    private LeaveDuration duration;

    private String reason;

    private LocalDateTime appliedAt = LocalDateTime.now();

    private String adminComment;

    //getters
    public Long getId(){
        return id;
    }
    public Employee getEmployee(){
        return employee;
    }
    public LocalDate getStartDate(){
        return startDate;
    }
    public LocalDate getEndDate(){
        return endDate;
    }

    public LeaveStatus getStatus() {
        return status;
    }
    public LeaveType getLeaveType(){
        return leaveType;
    }

    public LeaveDuration getDuration(){
        return duration;
    }
    public String getReason() {
        return reason;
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

    public void setEmployee(Employee employee) {
        this.employee = employee;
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

    public void setStatus(LeaveStatus status) {
        this.status = status;
    }

    public void setDuration(LeaveDuration duration) {
        this.duration = duration;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setAppliedAt(LocalDateTime appliedAt) {
        this.appliedAt = appliedAt;
    }

    public void setAdminComment(String adminComment) {
        this.adminComment = adminComment;
    }
}
