package com.ems.ems.service;

import com.ems.ems.dto.ProjectRequestDTO;
import com.ems.ems.dto.ProjectResponseDTO;
import com.ems.ems.entity.Employee;
import com.ems.ems.entity.Project;
import com.ems.ems.repository.ProjectRepository;
import com.ems.ems.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private EmployeeRepository employeeRepository;


    // CREATE
    public ProjectResponseDTO saveProject(ProjectRequestDTO dto) {

        Project project = new Project();

        project.setProjectName(dto.getProjectName());
        project.setDescription(dto.getDescription());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setStatus("ACTIVE");

        Project saved = projectRepository.save(project);

        return mapToResponseDTO(saved);
    }

    // GET ALL
    public List<ProjectResponseDTO> getAllProjects() {

        List<Project> projects = projectRepository.findByStatus("ACTIVE");
        List<ProjectResponseDTO> responseList = new ArrayList<>();

        for (Project project : projects) {
            responseList.add(mapToResponseDTO(project));
        }

        return responseList;
    }

    // GET BY ID
    public ProjectResponseDTO getProjectById(Long id) {

        Project project = projectRepository
                .findByIdAndStatus(id, "ACTIVE")
                .orElseThrow(() -> new RuntimeException("Project not found"));

        return mapToResponseDTO(project);
    }

    // UPDATE
    public ProjectResponseDTO updateProject(Long id, ProjectRequestDTO dto) {

        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        project.setProjectName(dto.getProjectName());
        project.setDescription(dto.getDescription());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());

        Project updated = projectRepository.save(project);

        return mapToResponseDTO(updated);
    }

    // SOFT DELETE
    public void deleteProject(Long id) {

        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        project.setStatus("INACTIVE");

        projectRepository.save(project);
    }

    // MAPPING METHOD
    private ProjectResponseDTO mapToResponseDTO(Project project) {

        ProjectResponseDTO dto = new ProjectResponseDTO();

        dto.setId(project.getId());
        dto.setProjectName(project.getProjectName());
        dto.setDescription(project.getDescription());
        dto.setStartDate(project.getStartDate());
        dto.setEndDate(project.getEndDate());
        dto.setStatus(project.getStatus());

        return dto;
    }

    public void assignEmployeeToProject(Long projectId, Long employeeId) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        project.getEmployees().add(employee);

        projectRepository.save(project);
    }

    public List<Employee> getEmployeesByProject(Long projectId) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        return project.getEmployees();
    }
}