package com.aatish.employee.controller;

// import org.springframework.beans.factory.annotation.Autowired;
import com.aatish.employee.service.EmployeeService;
import com.aatish.employee.dto.EmployeeDto;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/departments")
public class EmployeeController {
    // @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) {
        EmployeeDto savedEmployee = employeeService.addEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @GetMapping("/{departmentId}/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long departmentId,
            @PathVariable Long id) {
        EmployeeDto employeeDto = employeeService.getEmployeeById(departmentId, id);

        return new ResponseEntity<>(employeeDto, HttpStatus.OK);
    }

}
