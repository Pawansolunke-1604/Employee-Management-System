package com.ems.ems.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class LeaveBalance {


        @Id
        private Long employeeId;

        private int totalLeaves;
        private int usedLeaves;
        private int remainingLeaves;

        // getters/setters

    public Long getEmployeeId(){
        return employeeId;
    }
    public int getTotalLeaves(){
        return totalLeaves;
    }
    public int getUsedLeaves(){
        return usedLeaves;
    }
    public int getRemainingLeaves(){
        return remainingLeaves;
    }

    public void setEmployeeId(Long employeeId){
        this.employeeId=employeeId;
    }
    public void setTotalLeaves(int totalLeaves){
        this.totalLeaves=totalLeaves;
    }
    public void setUsedLeaves(int usedLeaves){
        this.usedLeaves=usedLeaves;
    }
    public void setRemainingLeaves(int remainingLeaves){
        this.remainingLeaves=remainingLeaves;
    }

}
