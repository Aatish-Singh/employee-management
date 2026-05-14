package com.aatish.employee.service;
import java.util.List;
import com.aatish.employee.dto.DepartmentDto;
public interface DepartmentService {

    DepartmentDto addDepartment(DepartmentDto departmentDto);

    DepartmentDto getDepartment(Long id);
    
    List<DepartmentDto> getAllDepartments();
    
    DepartmentDto updateDepartment(Long departmentId, DepartmentDto departmentDto);

    void deleteDepartment(Long departmentId );
    
}
