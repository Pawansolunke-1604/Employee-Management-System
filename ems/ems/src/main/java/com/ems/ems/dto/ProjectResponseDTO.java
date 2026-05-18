package com.ems.ems.dto;

import java.time.LocalDate;

public class ProjectResponseDTO {

    private Long id;
    private String projectName;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    public ProjectResponseDTO() {
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }

    public String getProjectName() {
        return projectName;
    }
    public void setProjectName(String projectName){
        this.projectName=projectName;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description){
        this.description=description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDate startDate){
        this.startDate=startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDate endDate){
        this.endDate=endDate;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }
}