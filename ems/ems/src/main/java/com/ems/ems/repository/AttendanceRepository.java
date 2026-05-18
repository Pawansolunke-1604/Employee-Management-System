package com.ems.ems.repository;

import com.ems.ems.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance,Long>{
    List<Attendance> findByEmployeeId(Long employeeId);

}


