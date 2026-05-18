package com.ems.ems.service;

import com.ems.ems.dto.DepartmentRequestDTO;
import com.ems.ems.dto.DepartmentResponseDTO;
import com.ems.ems.dto.EmployeeResponseDTO;
import com.ems.ems.entity.Department;
import com.ems.ems.entity.Employee;
import com.ems.ems.repository.DepartmentRepository;
import com.ems.ems.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    // CREATE
    public DepartmentResponseDTO saveDepartment(DepartmentRequestDTO dto) {

        // ✅ VALIDATION (IMPORTANT)
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new RuntimeException("Department name is required");
        }

        // ✅ TRIM NAME (BEST PRACTICE)
        String deptName = dto.getName().trim();

        // ✅ CHECK DUPLICATE
        if (departmentRepository.existsByName(deptName)) {
            throw new RuntimeException("Department already exists");
        }

        Department department = new Department();
        department.setName(deptName);
        department.setDescription(dto.getDescription());
        department.setStatus("ACTIVE");
        department.setCreatedAt(LocalDateTime.now());
        department.setUpdatedAt(LocalDateTime.now());

        Department saved = departmentRepository.save(department);

        return mapToResponseDTO(saved);
    }

    // GET ALL
    public List<DepartmentResponseDTO> getAllDepartments() {

        List<Department> departments = departmentRepository.findByStatus("ACTIVE");
        List<DepartmentResponseDTO> responseList = new ArrayList<>();

        for (Department dept : departments) {
            responseList.add(mapToResponseDTO(dept));
        }

        return responseList;
    }

    // GET BY ID
    public DepartmentResponseDTO getDepartmentById(Long id) {

        Department department = departmentRepository
                .findByIdAndStatus(id, "ACTIVE")
                .orElseThrow(() -> new RuntimeException("Department not found"));

        return mapToResponseDTO(department);
    }

    // UPDATE
    public DepartmentResponseDTO updateDepartment(Long id, DepartmentRequestDTO dto) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        department.setName(dto.getName());
        department.setDescription(dto.getDescription());
        department.setUpdatedAt(LocalDateTime.now());

        Department updated = departmentRepository.save(department);

        return mapToResponseDTO(updated);
    }

    // SOFT DELETE
    public void deleteDepartment(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        department.setStatus("INACTIVE");
        department.setUpdatedAt(LocalDateTime.now());

        departmentRepository.save(department);
    }

    // MAPPING METHOD
    private DepartmentResponseDTO mapToResponseDTO(Department department) {

        DepartmentResponseDTO dto = new DepartmentResponseDTO();

        dto.setId(department.getId());
        dto.setName(department.getName());
        dto.setDescription(department.getDescription());
        dto.setStatus(department.getStatus());

        return dto;
    }

    public List<EmployeeResponseDTO> getEmployeesByDepartment(Long deptId) {

        // check department exists
        Department department = departmentRepository.findByIdAndStatus(deptId, "ACTIVE")
                .orElseThrow(() -> new RuntimeException("Department not found"));

        // fetch employees
        List<Employee> employees = employeeRepository.findByDepartmentId(deptId);

        List<EmployeeResponseDTO> responseList = new ArrayList<>();

        for (Employee emp : employees) {
            EmployeeResponseDTO dto = new EmployeeResponseDTO();

            dto.setId(emp.getId());
            dto.setFirstName(emp.getFirstName());
            dto.setLastName(emp.getLastName());
            dto.setDesignation(emp.getDesignation());

            // optional: department info
            dto.setDepartmentId(department.getId());
             // only if DTO has this

            responseList.add(dto);
        }

        return responseList;
    }
}