package com.ems.ems.dto;

public class DepartmentRequestDTO {

    private String name ;
    private String description;

    public DepartmentRequestDTO(){}

    //getter and setter

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name =name;
    }
    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description=description;
    }
}
