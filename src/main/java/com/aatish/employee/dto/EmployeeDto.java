package com.aatish.employee.dto;



public class EmployeeDto {

    private long id;  
    private String firstName;
    private String lastName; 
    private String email;
    private long departmentId;

    // constructor
    public EmployeeDto(){}
    public EmployeeDto(long id, String firstName, String lastName, String email, long departmentId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.departmentId = departmentId;
        // getter and setter
    }

    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id=id;
    }

    public String getFirstName(){
        return firstName;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }

    public String getLastName(){
        return lastName;
    }
    public void setLastName(String lastName){
        this.lastName= lastName;
    }

    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }

    public Long getDepartmentId(){
        return departmentId;
    }
    public void setDepartmentId(long departmentId){
        this.departmentId=departmentId;
    }
}