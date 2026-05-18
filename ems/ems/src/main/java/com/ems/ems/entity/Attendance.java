package com.ems.ems.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name ="attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String status;
    private LocalTime checkIn;
    private LocalTime checkOut;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    // constructor

    public Attendance(){}

    //getter and setter

    public String getStatus(){
        return status;
    }
    public Long getId(){
    return id;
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

    //setter

    public void setId(Long id){
        this.id =id;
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

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }




}
