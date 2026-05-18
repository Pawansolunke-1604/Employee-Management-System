package com.ems.ems.repository;

import com.ems.ems.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByStatus(String status);

    Optional<Project> findByIdAndStatus(Long id, String status);

}