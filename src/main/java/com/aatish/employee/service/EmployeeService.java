package com.aatish.employee.service;

// import java.util.List;
import com.aatish.employee.dto.EmployeeDto;
public interface EmployeeService {
    
    public EmployeeDto addEmployee(EmployeeDto employeeDto);

    EmployeeDto getEmployeeById(Long departmentId, Long id);

    // List<EmployeeDto> getAllEmployee();//global List

    EmployeeDto updateEmployee(Long departmentId,Long employeeId, EmployeeDto employeeDto);

    void deleteEmployeeById(Long DepartmentId, Long emplyeeId);
}
