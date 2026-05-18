package com.ems.ems.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    @Column(unique = true)
    private String email;

    private String phone;
    private Double salary;
    private String designation;
    private String status;

    private LocalDate joiningDate;

    // default constructor

    public Employee(){}

    // getter


    public Long getId() {
        return id;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return  lastName;
    }
    public String getEmail(){
        return email;
    }
    public String getPhone(){
        return phone;
    }
    public Double getSalary(){
        return salary;
    }
    public String getDesignation(){
        return designation;
    }
    public String getStatus(){
        return status;
    }
    public LocalDate getJoiningDate(){
        return joiningDate;
    }

    // setter for all

    public void setId(Long id){
        this.id =id;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }
    public void setLastName(String lastName){
        this.lastName =lastName;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public void setPhone(String phone){
        this.phone=phone;
    }
    public void setSalary(Double salary){
        this.salary=salary;
    }
    public void setDesignation(String designation){
        this.designation =designation;
    }
    public void setStatus(String status){
        this.status=status;
    }
    public void setJoiningDate(LocalDate joiningDate){
        this.joiningDate =joiningDate;
    }

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    //getter and setter

    public User getUser(){
        return user;
    }
    public void setUser(User user){
        this.user=user;
    }

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @ManyToMany(mappedBy = "employees")
    @JsonIgnore
    private List<Project> projects = new ArrayList<>();

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }


}
