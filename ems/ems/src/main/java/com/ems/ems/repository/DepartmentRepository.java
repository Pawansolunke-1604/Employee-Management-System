package com.ems.ems.repository;

import com.ems.ems.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    List<Department> findByStatus(String status);

    Optional<Department> findByIdAndStatus(Long id, String status);

    boolean existsByName(String name);
}
