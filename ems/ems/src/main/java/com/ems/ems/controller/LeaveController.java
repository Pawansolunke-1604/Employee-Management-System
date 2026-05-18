package com.ems.ems.controller;

import com.ems.ems.dto.ApiResponse;
import com.ems.ems.dto.LeaveRequestDTO;
import com.ems.ems.dto.LeaveResponseDTO;
import com.ems.ems.service.LeaveService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    // ===============================
    // 👨‍💼 EMPLOYEE
    // ===============================

    // ✅ Apply leave (employeeId will be taken from logged-in user)
    @PreAuthorize("hasRole('EMPLOYEE')")
    @PostMapping("/apply")
    public ResponseEntity<ApiResponse<LeaveResponseDTO>> applyLeave(
            @RequestBody LeaveRequestDTO dto) {

        LeaveResponseDTO leave = leaveService.applyLeave(dto);

        return ResponseEntity.ok(
                new ApiResponse<>("Leave applied successfully", leave)
        );
    }

    // ✅ Get ONLY logged-in employee leaves (SECURE)
    @PreAuthorize("hasRole('EMPLOYEE')")
    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<LeaveResponseDTO>>> getMyLeaves() {

        List<LeaveResponseDTO> leaves = leaveService.getMyLeavesForLoggedInUser();

        return ResponseEntity.ok(
                new ApiResponse<>("My leaves fetched successfully", leaves)
        );
    }

    // ===============================
    // 👨‍💻 ADMIN
    // ===============================

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<LeaveResponseDTO>>> getAllLeaves() {

        List<LeaveResponseDTO> leaves = leaveService.getAllLeaves();

        return ResponseEntity.ok(
                new ApiResponse<>("All leaves fetched", leaves)
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/approve")
    public ResponseEntity<ApiResponse<LeaveResponseDTO>> approveLeave(
            @PathVariable Long id,
            @RequestParam String comment) {

        LeaveResponseDTO leave = leaveService.approveLeave(id, comment);

        return ResponseEntity.ok(
                new ApiResponse<>("Leave approved", leave)
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/reject")
    public ResponseEntity<ApiResponse<LeaveResponseDTO>> rejectLeave(
            @PathVariable Long id,
            @RequestParam String comment) {

        LeaveResponseDTO leave = leaveService.rejectLeave(id, comment);

        return ResponseEntity.ok(
                new ApiResponse<>("Leave rejected", leave)
        );
    }
}