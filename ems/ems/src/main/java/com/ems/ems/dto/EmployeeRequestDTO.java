package com.ems.ems.dto;
import java.time.LocalDate;

public class EmployeeRequestDTO {

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Double salary;
    private String designation;
    private LocalDate joiningDate;
    private String password;
    private Long departmentId;

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    //default constructor
    public EmployeeRequestDTO(){}

    //getter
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
    public String getDesignation(){
        return designation;
    }
    public Double getSalary(){
        return salary;
    }
    public LocalDate getJoiningDate(){
        return joiningDate;
    }

    //setter

    public void setFirstName(String firstName){
        this.firstName=firstName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public void setPhone(String phone){
        this.phone =phone;
    }
    public void setSalary(Double salary){
        this.salary=salary;
    }
    public void setDesignation(String designation){
        this.designation=designation;
    }
    public void setJoiningDate(LocalDate joiningDate){
        this.joiningDate =joiningDate;
    }

    public String getPassword(){
        return password;
    }
    public void setPassword(String password){
        this.password=password;
    }

}










