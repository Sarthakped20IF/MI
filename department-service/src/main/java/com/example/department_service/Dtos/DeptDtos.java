package com.example.department_service.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DeptDtos {
    private Long id;
    private String name;
    private String code;
}
