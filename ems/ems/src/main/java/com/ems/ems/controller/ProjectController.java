package com.ems.ems.controller;

import com.ems.ems.dto.ProjectRequestDTO;
import com.ems.ems.dto.ProjectResponseDTO;
import com.ems.ems.dto.ApiResponse;
import com.ems.ems.entity.Employee;
import com.ems.ems.service.ProjectService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    // CREATE PROJECT
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ApiResponse<ProjectResponseDTO> createProject(
            @RequestBody ProjectRequestDTO dto) {

        ProjectResponseDTO response =
                projectService.saveProject(dto);

        return new ApiResponse<>("Project created successfully", response);
    }

    // GET ALL PROJECTS
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ApiResponse<List<ProjectResponseDTO>> getAllProjects() {

        List<ProjectResponseDTO> projects =
                projectService.getAllProjects();

        return new ApiResponse<>("Projects fetched successfully", projects);
    }

    // GET PROJECT BY ID
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ApiResponse<ProjectResponseDTO> getProjectById(
            @PathVariable Long id) {

        ProjectResponseDTO project =
                projectService.getProjectById(id);

        return new ApiResponse<>("Project fetched successfully", project);
    }
    //get employee
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{projectId}/employees")
    public ApiResponse<List<Employee>> getProjectEmployees(@PathVariable Long projectId) {

        List<Employee> employees = projectService.getEmployeesByProject(projectId);

        return new ApiResponse<>("Employees fetched successfully", employees);
    }

    // UPDATE PROJECT
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ApiResponse<ProjectResponseDTO> updateProject(
            @PathVariable Long id,
            @RequestBody ProjectRequestDTO dto) {

        ProjectResponseDTO updated =
                projectService.updateProject(id, dto);

        return new ApiResponse<>("Project updated successfully", updated);
    }

    // DELETE PROJECT
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteProject(@PathVariable Long id) {

        projectService.deleteProject(id);

        return new ApiResponse<>("Project deleted successfully", null);
    }
  //assign project
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{projectId}/employees/{employeeId}")
    public ApiResponse<String> assignEmployeeToProject(
            @PathVariable Long projectId,
            @PathVariable Long employeeId) {

        projectService.assignEmployeeToProject(projectId, employeeId);

        return new ApiResponse<>("Employee assigned to project successfully", null);
    }
}