package com.smartqueue.hospital.controller;

import com.smartqueue.hospital.entity.Department;
import com.smartqueue.hospital.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.smartqueue.hospital.entity.Token;
import com.smartqueue.hospital.service.TokenService;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;
    private final TokenService tokenService;

    @GetMapping("/hospital/{hospitalId}")
    public List<Department> getDepartmentsByHospital(@PathVariable Long hospitalId) {
        return departmentService.getDepartmentsByHospital(hospitalId);
    }

    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }

    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return departmentService.createDepartment(department);
    }

    @GetMapping("/{departmentId}/queue")
    public List<Token> getDepartmentQueue(@PathVariable Long departmentId) {
        return tokenService.getDepartmentQueue(departmentId);
    }
}