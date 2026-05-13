package com.aatish.employee.repository;

import com.aatish.employee.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long>{

   public Department findById(long id);
    
}
