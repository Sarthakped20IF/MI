package com.example.department_service.Repository;

//package com.example.department.repository;

//import com.example.department.entity.Department;
import com.example.department_service.Entity.DeptEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeptRepo
        extends JpaRepository<DeptEntity, Long> {
}
