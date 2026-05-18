package com.ems.ems.service;


import com.ems.ems.dto.EmployeeRequestDTO;
import com.ems.ems.dto.EmployeeResponseDTO;
import com.ems.ems.entity.Department;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ems.ems.entity.Employee;
import com.ems.ems.repository.EmployeeRepository;
import com.ems.ems.enums.Role;
import com.ems.ems.entity.User;
import com.ems.ems.repository.UserRepository;
import com.ems.ems.repository.DepartmentRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO dto){

        // create user (for login)
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.ROLE_EMPLOYEE);




        Employee employee = new Employee();

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setSalary(dto.getSalary());
        employee.setDesignation(dto.getDesignation());
        employee.setJoiningDate(dto.getJoiningDate());


        employee.setStatus("ACTIVE"); // internally controlled

            employee.setUser(user);

        Department department = departmentRepository
                .findByIdAndStatus(dto.getDepartmentId(), "ACTIVE")
                .orElseThrow(() -> new RuntimeException("Department not found"));

        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);
        return mapToResponseDTO(savedEmployee);


    }

    private EmployeeResponseDTO mapToResponseDTO(Employee employee){

        EmployeeResponseDTO dto = new EmployeeResponseDTO();

        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setPhone(employee.getPhone());
        dto.setSalary(employee.getSalary());
        dto.setDesignation(employee.getDesignation());
        dto.setStatus(employee.getStatus());
        dto.setJoiningDate(employee.getJoiningDate());


        if(employee.getDepartment() != null){
            dto.setDepartmentId(employee.getDepartment().getId());

        }
       

        return dto;
    }

    public EmployeeResponseDTO getEmployeeById(Long id){

        Employee employee = employeeRepository
                .findByIdAndStatus(id, "ACTIVE")
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return mapToResponseDTO(employee);
    }

    public List<EmployeeResponseDTO> getAllEmployees(){

        List<Employee> employees = employeeRepository.findByStatus("ACTIVE");
        List<EmployeeResponseDTO> responseList = new ArrayList<>();

        for(Employee employee :employees){
            responseList.add(mapToResponseDTO(employee));
        }
        return responseList;
    }


    public EmployeeResponseDTO updateEmployee(Long id,EmployeeRequestDTO dto){

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("employee is not found "));

        //update fields
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setSalary(dto.getSalary());

        Employee updatedEmployee = employeeRepository.save(employee);

        return mapToResponseDTO((updatedEmployee));
    }

    public void deleteEmployee(Long id){
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("employee is not found"));
        employee.setStatus("INACTIVE");

        employeeRepository.save(employee);
    }

    public EmployeeResponseDTO getLoggedInEmployee() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        Employee employee = employeeRepository
                .findByEmailAndStatus(email, "ACTIVE")
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return mapToResponseDTO(employee);
    }






}
