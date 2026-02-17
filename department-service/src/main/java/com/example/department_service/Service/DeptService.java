package com.example.department_service.Service;


import com.example.department_service.Entity.DeptEntity;
import com.example.department_service.Repository.DeptRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeptService {

    private final DeptRepo repository;

    public DeptEntity createDepartment(DeptEntity department) {
        return repository.save(department);
    }

    public DeptEntity getDepartment(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }
}
