package com.ems.ems.dto;

import java.time.LocalDate;


public class EmployeeResponseDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private Double salary;
    private String designation;
    private String status;
    private LocalDate joiningDate;
    private Long departmentId;


    // to get the data from the putup


    // default constructor
    public EmployeeResponseDTO(){}

    // getter
    public Long getId(){
        return id;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public String getEmail(){
        return email;
    }
    public String getPhone(){
        return phone;
    }
    public String getStatus(){
        return status;
    }
    public String getDesignation(){
        return designation;
    }
    public LocalDate getJoiningDate(){
        return joiningDate;
    }
    public Double getSalary(){
        return salary;
    }

    public Long getDepartmentId(){
        return departmentId;
    }





    //setter
    public void setId(Long id){
        this.id =id;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }
    public void setPhone(String phone){
        this.phone=phone;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public void setSalary(Double salary){
        this.salary=salary;
    }
    public void setDesignation(String designation){
        this.designation=designation;
    }
    public void setStatus(String status){
        this.status=status;
    }
    public void setJoiningDate(LocalDate joiningDate){
        this.joiningDate=joiningDate;
    }
    public void setDepartmentId(Long departmentId){
        this.departmentId=departmentId;
    }






}
