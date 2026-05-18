package com.ems.ems.repository;

import com.ems.ems.entity.Leave;
import com.ems.ems.enums.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LeaveRepository extends JpaRepository<Leave,Long> {

    List<Leave> findByEmployeeId(Long employeeId);

    List<Leave> findByStatus(LeaveStatus status);

    // for overlap validation (important later)
    @Query("SELECT l FROM Leave l WHERE l.employee.id = :empId AND " +
            "(:startDate <= l.endDate AND :endDate >= l.startDate)")
    List<Leave> findOverlappingLeaves(Long empId, LocalDate startDate, LocalDate endDate);
}
