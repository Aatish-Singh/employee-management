package com.aatish.employee.service.impl;


import java.util.List;
import java.util.stream.Collectors;

import com.aatish.employee.dto.DepartmentDto;
import com.aatish.employee.service.DepartmentService;
import com.aatish.employee.entity.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.aatish.employee.exception.ResponseNotFoundException;
import com.aatish.employee.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    DepartmentRepository departmentRepository;

    ModelMapper modelMapper= new ModelMapper();

    //@Autowired
    public DepartmentServiceImpl(DepartmentRepository departmentRepository,
                                 ModelMapper modelMapper){
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
                                 }
    

    
    @Override
    public DepartmentDto addDepartment(DepartmentDto departmentDto) {

    Department department = modelMapper.map(departmentDto, Department.class);

    Department savedDepartment= departmentRepository.save(department);

    return modelMapper.map(savedDepartment, DepartmentDto.class);
    }

    @Override
    public DepartmentDto getDepartment(Long id){
        Department department = departmentRepository.findById(id).orElseThrow(
            ()-> new ResponseNotFoundException("Department not found"));

        return modelMapper.map(department, DepartmentDto.class);    
    }
    
    @Override
    public DepartmentDto updateDepartment(Long departmentId, DepartmentDto departmentDto) {
      
         Department department = departmentRepository.findById(departmentId)
                    .orElseThrow(() -> new ResponseNotFoundException("department not found with id:"+ departmentId));
        
        department.setDepartmentName(departmentDto.getdepartmentName());
        department.setDescription(departmentDto.getDescription());
        
        Department updatedDepartment = departmentRepository.save(department);

        return modelMapper.map(updatedDepartment, DepartmentDto.class);
    }
    
    @Override
    public List<DepartmentDto> getAllDepartments() {
     List<Department> departments= departmentRepository.findAll();
       return departments.stream()
                .map((department) -> modelMapper.map(department, DepartmentDto.class))
                .collect(Collectors.toList());
    }

  
   @Override
    public void deleteDepartment(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResponseNotFoundException("Department not found with id: " + id));

        departmentRepository.deleteById(id);
    }
}
