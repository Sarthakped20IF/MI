package com.example.department_service.Controller;

import com.example.department_service.Entity.DeptEntity;
import com.example.department_service.Service.DeptService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DeptController {

    private final DeptService service;

    @PostMapping
    public DeptEntity create(@RequestBody DeptEntity department) {
        return service.createDepartment(department);
    }

    @GetMapping("/{id}")
    public DeptEntity get(@PathVariable Long id) {
        return service.getDepartment(id);
    }
}

