package com.ems.ems.dto;

import java.time.LocalDate;
import java.time.LocalTime;


public class AttendanceResponseDTO {

    private Long id;
    private Long employeeId;
    private String status;
    private LocalDate date;
    private LocalTime checkIn;
    private LocalTime checkOut;
    private String employeeName;

    // getter and setter

    public Long getId(){
        return id;
    }
    public Long getEmployeeId(){
        return employeeId;
    }
    public String getStatus(){
        return status;
    }
    public LocalDate getDate(){
        return date;
    }
    public LocalTime getCheckIn(){
        return checkIn;
    }
    public LocalTime getCheckOut(){
        return checkOut;
    }
    public String getEmployeeName(){return employeeName;}

    //setter
    public void setId(Long id){
        this.id =id;
    }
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
    public void setEmployeeName(String employeeName){this.employeeName=employeeName;}

}
