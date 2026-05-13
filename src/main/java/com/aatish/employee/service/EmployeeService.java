package com.aatish.employee.service;

// import java.util.List;
import com.aatish.employee.dto.EmployeeDto;
public interface EmployeeService {
    
    public EmployeeDto addEmployee(EmployeeDto employeeDto);

    EmployeeDto getEmployeeById(Long departmentId, Long id);

    // List<EmployeeDto> getAllEmployee();//global List

    EmployeeDto updateEmployeeById(long id, EmployeeDto employeeDto);

    void deleteEmployeeById(long id);
}
