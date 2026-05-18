package com.ems.ems.dto;


import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalTime;

public class AttendanceRequestDTO {

    private Long employeeId;
    private LocalDate date;
    private String status;
    private LocalTime checkIn;
    private LocalTime checkOut;

    //getter and setter

    public Long getEmployeeId(){
        return employeeId;
    }
    public LocalDate getDate(){
        return date;
    }
    public String getStatus(){
        return status;
    }
    public LocalTime getCheckIn(){
        return checkIn;
    }
    public LocalTime getCheckOut(){
        return checkOut;
    }

    //setters

   public void setEmployeeId(Long employeeId){
        this.employeeId=employeeId;
   }
   public void setStatus(String status){
        this.status=status;
   }
   public void setDate(LocalDate date){
        this.date=date;
   }
   public void setCheckIn(LocalTime checkIn){
        this.checkIn=checkIn;
   }
   public void setCheckOut(LocalTime checkOut){
        this.checkOut=checkOut;
   }



}
