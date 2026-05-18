package com.ems.ems.controller;
import com.ems.ems.dto.EmployeeResponseDTO;
import com.ems.ems.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.ems.ems.entity.Employee;
import com.ems.ems.service.EmployeeService;
import java.util.List;
import com.ems.ems.dto.EmployeeRequestDTO;
import com.ems.ems.dto.ApiResponse;



@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ApiResponse<EmployeeResponseDTO> addEmployee(
            @RequestBody EmployeeRequestDTO dto) {

        EmployeeResponseDTO response =
                employeeService.saveEmployee(dto);

        return new ApiResponse<>("Employee added successfully", response);
    }


    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/{id}")
    public ApiResponse<EmployeeResponseDTO> getEmployeeById(@PathVariable Long id){

        EmployeeResponseDTO employee =employeeService.getEmployeeById(id);

        return new ApiResponse<>("Employee fetched successfully " ,employee);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ApiResponse<List<EmployeeResponseDTO>> getAllEmployees(){

        List<EmployeeResponseDTO> employees = employeeService.getAllEmployees();

        return new ApiResponse<>("Employees fetched successfully",employees);
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @GetMapping("/me")
    public ApiResponse<EmployeeResponseDTO> getMyProfile(){

        EmployeeResponseDTO employee = employeeService.getLoggedInEmployee();

        return new ApiResponse<>("Profile fetched successfully", employee);
    }

    // update employees by id
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ApiResponse<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @RequestBody EmployeeRequestDTO dto){
        EmployeeResponseDTO updatedEmployee = employeeService.updateEmployee(id,dto);

        return new ApiResponse<>("employee updated successfully",updatedEmployee);
    }

    //delete by id
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteEmployee(@PathVariable Long id ){
        employeeService.deleteEmployee(id);

        return new ApiResponse<>("employee is deleted successfully",null);
    }




}
