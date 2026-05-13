package com.aatish.employee.dto;

public class DepartmentDto {

    private Long id;

    private String departmentName;
   
    private String description;

    // private List<EmployeeDto> employees;

    //constructor
    public DepartmentDto(){}
    public DepartmentDto(long id, String departmentName, String description){
        this.id=id;
        this.departmentName=departmentName;
        this.description=description;

    }

    //getter and setters
    public long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }

    public String getdepartmentName(){
        return departmentName;
    }
    public void setDepartmentName(String departmentName){
        this.departmentName=departmentName;
    }

    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description=description;
    }

}