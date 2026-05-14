package com.aatish.employee.controller;

// import org.springframework.beans.factory.annotation.Autowired;
import com.aatish.employee.service.EmployeeService;
import com.aatish.employee.dto.EmployeeDto;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/departments")
public class EmployeeController {
    // @Autowired
    private EmployeeService employeeService;

    @PostMapping("/{departmenId}/employees")
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) {
        EmployeeDto savedEmployee = employeeService.addEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @GetMapping("/{departmentId}/employees/{employeeId}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long departmentId,
            @PathVariable Long employeeId) {
        EmployeeDto employeeDto = employeeService.getEmployeeById(departmentId, employeeId);

        return new ResponseEntity<>(employeeDto, HttpStatus.OK);
    }

    @PutMapping("/{departmentId}/employees/{employeeId}")
    public ResponseEntity<EmployeeDto> updateEmployeeById(@PathVariable Long departmentId,
            @PathVariable Long employeeId,
            @RequestBody EmployeeDto employeeDto) {
        EmployeeDto updatedEmployee = employeeService.updateEmployee(departmentId, employeeId, employeeDto);

        return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
    }

    @DeleteMapping("{departmentId}/employees/{employeeId}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable Long departmentId,
            @PathVariable Long employeeId) {
        employeeService.deleteEmployeeById(departmentId, employeeId);
        return new ResponseEntity<>("Employee deleted successfully", HttpStatus.OK);
    }

}
