package com.ems.ems.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ems.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByStatus(String status);

    Optional<Employee> findByIdAndStatus(Long id, String status);
    Optional<Employee> findByEmailAndStatus(String email, String status);
    List<Employee> findByDepartmentId(Long departmentId);
    Optional<Employee> findByEmail(String email);

}