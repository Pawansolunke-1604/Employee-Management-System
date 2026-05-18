package com.ems.ems.service;

import com.ems.ems.dto.LeaveRequestDTO;
import com.ems.ems.dto.LeaveResponseDTO;
import com.ems.ems.entity.Employee;
import com.ems.ems.entity.Leave;
import com.ems.ems.entity.LeaveBalance;
import com.ems.ems.enums.LeaveDuration;
import com.ems.ems.enums.LeaveStatus;
import com.ems.ems.repository.EmployeeRepository;
import com.ems.ems.repository.LeaveBalanceRepository;
import com.ems.ems.repository.LeaveRepository;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private LeaveBalanceRepository leaveBalanceRepository;


    // ===============================
    // APPLY LEAVE
    // ===============================
    public LeaveResponseDTO applyLeave(LeaveRequestDTO dto) {

        if (dto.getStartDate().isAfter(dto.getEndDate())) {
            throw new RuntimeException("Start date cannot be after end date");
        }

        // ✅ GET LOGGED-IN USER (FIXED)
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Employee emp = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // 🔥 Overlap check
        List<Leave> overlappingLeaves = leaveRepository.findOverlappingLeaves(
                emp.getId(),
                dto.getStartDate(),
                dto.getEndDate()
        );

        if (!overlappingLeaves.isEmpty()) {
            throw new RuntimeException("Leave already applied for selected dates");
        }

        // 🔥 Calculate days
        long days = ChronoUnit.DAYS.between(
                dto.getStartDate(),
                dto.getEndDate()
        ) + 1;

        if (dto.getDuration() == LeaveDuration.HALF_DAY) {
            days = 1;
        }

        // 🔥 Balance check
        LeaveBalance balance = leaveBalanceRepository.findById(emp.getId())
                .orElseThrow(() -> new RuntimeException("Leave balance not found"));

        if (balance.getRemainingLeaves() < days) {
            throw new RuntimeException("Not enough leave balance");
        }

        // 🔥 Create leave
        Leave leave = new Leave();
        leave.setEmployee(emp);
        leave.setStartDate(dto.getStartDate());
        leave.setEndDate(dto.getEndDate());
        leave.setLeaveType(dto.getLeaveType());
        leave.setDuration(dto.getDuration());
        leave.setReason(dto.getReason());
        leave.setStatus(LeaveStatus.PENDING);
        leave.setAppliedAt(LocalDateTime.now());

        Leave savedLeave = leaveRepository.save(leave);

        return mapToDTO(savedLeave);
    }

    // ===============================
    // EMPLOYEE LEAVES
    // ===============================
    public List<LeaveResponseDTO> getMyLeaves(Long empId) {
        return leaveRepository.findByEmployeeId(empId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ===============================
    // ADMIN
    // ===============================
    public List<LeaveResponseDTO> getAllLeaves() {
        return leaveRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ===============================
    // APPROVE LEAVE
    // ===============================
    public LeaveResponseDTO approveLeave(Long leaveId, String comment) {

        Leave leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(LeaveStatus.APPROVED);
        leave.setAdminComment(comment);

        LeaveBalance balance = leaveBalanceRepository.findById(
                leave.getEmployee().getId()
        ).orElseThrow(() -> new RuntimeException("Leave balance not found"));

        long days = ChronoUnit.DAYS.between(
                leave.getStartDate(),
                leave.getEndDate()
        ) + 1;

        if (leave.getDuration() == LeaveDuration.HALF_DAY) {
            days = 1;
        }

        balance.setUsedLeaves(balance.getUsedLeaves() + (int) days);
        balance.setRemainingLeaves(balance.getRemainingLeaves() - (int) days);

        leaveBalanceRepository.save(balance);

        Leave updatedLeave = leaveRepository.save(leave);

        return mapToDTO(updatedLeave);
    }

    // ===============================
    // REJECT LEAVE
    // ===============================
    public LeaveResponseDTO rejectLeave(Long leaveId, String comment) {

        Leave leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(LeaveStatus.REJECTED);
        leave.setAdminComment(comment);

        Leave updatedLeave = leaveRepository.save(leave);

        return mapToDTO(updatedLeave);
    }

    // ===============================
    // 🔄 ENTITY → DTO MAPPER
    // ===============================
    private LeaveResponseDTO mapToDTO(Leave leave) {

        LeaveResponseDTO dto = new LeaveResponseDTO();

        dto.setId(leave.getId());
        dto.setEmployeeId(leave.getEmployee().getId());
        dto.setStartDate(leave.getStartDate());
        dto.setEndDate(leave.getEndDate());
        dto.setLeaveType(leave.getLeaveType());
        dto.setDuration(leave.getDuration());
        dto.setReason(leave.getReason());
        dto.setStatus(leave.getStatus());
        dto.setAppliedAt(leave.getAppliedAt());
        dto.setAdminComment(leave.getAdminComment());

        return dto;
    }
    public List<LeaveResponseDTO> getMyLeavesForLoggedInUser() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Employee emp = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return leaveRepository.findByEmployeeId(emp.getId())
                .stream()
                .map(this::mapToDTO)
                .toList();
    }
}