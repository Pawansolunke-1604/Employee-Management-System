package com.ems.ems.repository;

import com.ems.ems.entity.LeaveBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  LeaveBalanceRepository extends JpaRepository<LeaveBalance,Long> {
}
