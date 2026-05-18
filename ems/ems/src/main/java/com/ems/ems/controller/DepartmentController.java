package com.ems.ems.controller;

import com.ems.ems.dto.DepartmentRequestDTO;
import com.ems.ems.dto.DepartmentResponseDTO;
import com.ems.ems.dto.EmployeeResponseDTO;
import com.ems.ems.service.DepartmentService;
import com.ems.ems.dto.ApiResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ApiResponse<DepartmentResponseDTO> createDepartment(
            @RequestBody DepartmentRequestDTO dto) {

        DepartmentResponseDTO response =
                departmentService.saveDepartment(dto);

        return new ApiResponse<>("Department created successfully", response);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ApiResponse<List<DepartmentResponseDTO>> getAllDepartments() {

        List<DepartmentResponseDTO> departments =
                departmentService.getAllDepartments();

        return new ApiResponse<>("Departments fetched successfully", departments);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ApiResponse<DepartmentResponseDTO> getDepartmentById(
            @PathVariable Long id) {

        DepartmentResponseDTO department =
                departmentService.getDepartmentById(id);

        return new ApiResponse<>("Department fetched successfully", department);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}/employees")
    public ApiResponse<List<EmployeeResponseDTO>> getEmployeesByDepartment(
            @PathVariable Long id) {

        List<EmployeeResponseDTO> employees =
                departmentService.getEmployeesByDepartment(id);

        return new ApiResponse<>("Employees fetched successfully", employees);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ApiResponse<DepartmentResponseDTO> updateDepartment(
            @PathVariable Long id,
            @RequestBody DepartmentRequestDTO dto) {

        DepartmentResponseDTO updated =
                departmentService.updateDepartment(id, dto);

        return new ApiResponse<>("Department updated successfully", updated);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteDepartment(@PathVariable Long id) {

        departmentService.deleteDepartment(id);

        return new ApiResponse<>("Department deleted successfully", null);
    }
}