package com.dailycodebuffer.department_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dailycodebuffer.department_service.client.EmployeeClient;
import com.dailycodebuffer.department_service.model.Department;
import com.dailycodebuffer.department_service.repository.DepartmentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;



@RestController
@RequestMapping("/department")
@RequiredArgsConstructor
@Slf4j
public class DepartmentController {
    
    private final DepartmentRepository repository;
    private final EmployeeClient employeeClient;

    @PostMapping
    public Department add(@RequestBody Department department) {
        log.info("Department add: {}", department);
        return repository.addDepartment(department);
    }
    
    @GetMapping
    public List<Department> findAll() {
        log.info("find All Department");
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Department findById(@PathVariable("id") Long id) {
        log.info("Department find: id={}", id);
        return repository.findById(id);
    }
     
    @GetMapping("/with-employees")
    public List<Department> findAllwithEmployees() {
        log.info("find All Department with Employees");
        List<Department> departments = repository.findAll();
        departments.forEach(department -> 
            department.setEmployees(employeeClient.fingByDepartment(department.getId()))
        );
        return departments;
    }
}
