package com.aatish.employee.service.impl;

import com.aatish.employee.dto.*;
import com.aatish.employee.entity.*;
import com.aatish.employee.exception.*;

import com.aatish.employee.service.EmployeeService;
import com.aatish.employee.repository.EmployeeRepository;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.aatish.employee.exception.ResponseNotFoundException;
import com.aatish.employee.repository.DepartmentRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    ModelMapper modelMapper = new ModelMapper();

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               DepartmentRepository departmentRepository,
                               ModelMapper modelMapper
    ){
        this.modelMapper= modelMapper;
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }
    @Override
    public EmployeeDto addEmployee(EmployeeDto employeeDto) {

        Department department = null;
        if (employeeDto.getDepartmentId() != null) {
            department = departmentRepository.findById(employeeDto.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("department not found"));
        }

        Employee employee = modelMapper.map(employeeDto, Employee.class);

        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);
        EmployeeDto addedEmployee = modelMapper.map(savedEmployee, EmployeeDto.class);
        addedEmployee.setDepartmentId(employeeDto.getDepartmentId());
        return addedEmployee;
    }
    @Override
    public EmployeeDto getEmployeeById(Long departmentId, Long id){
        if(!departmentRepository.existsById(departmentId)){
            throw new ResponseNotFoundException("Department not found by id"+ departmentId);
        }


        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("employee not found"));

        if(employee.getDepartment()==null || !employee.getDepartment().getId().equals(departmentId)){
            throw new ResponseNotFoundException("Employee doesn't exist in this department");
        }
        
        EmployeeDto employeeDto =modelMapper.map(employee, EmployeeDto.class);
        employeeDto.setDepartmentId(departmentId);

        return employeeDto;
    }

    @Override
    public EmployeeDto updateEmployee(Long departmentId, Long employeeId, EmployeeDto employeeDto){
         if(!departmentRepository.existsById(departmentId)){
            throw new ResponseNotFoundException("Department not found by id"+ departmentId);
        }
        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("employee not found"));

        if(employee.getDepartment()==null || !employee.getDepartment().getId().equals(departmentId)){
            throw new ResponseNotFoundException("Employee doesn't exist in this department");
        }
        
        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName(employeeDto.getLastName());
        employee.setEmail(employeeDto.getEmail());
        
        Employee updatedEmployee= employeeRepository.save(employee);
        EmployeeDto savedEmployeeDto= modelMapper.map(updatedEmployee, EmployeeDto.class);
        savedEmployeeDto.setDepartmentId(departmentId);

        return savedEmployeeDto;

    }
    @Override
    public void deleteEmployeeById(Long departmentId, Long employeeId){
         if(!departmentRepository.existsById(departmentId)){
            throw new ResponseNotFoundException("Department not found by id"+ departmentId);
        }
        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("employee not found"));

        if(employee.getDepartment()==null || !employee.getDepartment().getId().equals(departmentId)){
            throw new ResponseNotFoundException("Employee doesn't exist in this department");
        }
        employeeRepository.delete(employee);

    }

}
