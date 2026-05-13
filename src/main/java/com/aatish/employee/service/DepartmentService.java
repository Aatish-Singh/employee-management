package com.aatish.employee.service;
import com.aatish.employee.dto.DepartmentDto;
public interface DepartmentService {
    DepartmentDto getAllDepartment();

    DepartmentDto addDepartment(DepartmentDto departmentDto);

    DepartmentDto updateDepartment(long department_id, DepartmentDto departmentDto);

    void deleteDepartment(long id );
    
}
