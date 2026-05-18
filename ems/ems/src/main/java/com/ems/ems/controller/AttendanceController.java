package com.ems.ems.controller;
import com.ems.ems.dto.AttendanceRequestDTO;
import com.ems.ems.dto.AttendanceResponseDTO;
import com.ems.ems.dto.ApiResponse;
import com.ems.ems.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;
    // post the attendance for an employee using employee id
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ApiResponse<AttendanceResponseDTO> markAttendance(
            @RequestBody AttendanceRequestDTO dto){

        AttendanceResponseDTO response =
                attendanceService.markAttendance(dto);
        return new ApiResponse<>("Attendance marked successfully",response);

    }

        // for all attendance fetching
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ApiResponse<List<AttendanceResponseDTO>> getAllAttendance(){

        List<AttendanceResponseDTO> response =
                attendanceService.getAllAttendance();

        return new ApiResponse<>("Attendance fetched successfully",response);

    }

    // for employee attendance fetching
    @PreAuthorize(" hasRole('ADMIN')")
    @GetMapping("/employees/{employeeId}")
    public ApiResponse<List<AttendanceResponseDTO>> getEmployeeAttendance(
            @PathVariable Long employeeId) {

        List<AttendanceResponseDTO> response =
                attendanceService.getAttendanceByEmployee(employeeId);

        return new ApiResponse<>("Employee attendance fetched successfully", response);
    }

        // attendance for an every employee who can check only there
    @PreAuthorize("hasRole('EMPLOYEE')")
    @GetMapping("/me")
    public ApiResponse<List<AttendanceResponseDTO>> getMyAttendance(){

        List<AttendanceResponseDTO> response =
                attendanceService.getMyAttendance();

        return new ApiResponse<>("Attendance fetched successfully", response);
    }




}
