package com.dailycodebuffer.employee_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dailycodebuffer.employee_service.model.Employee;
import com.dailycodebuffer.employee_service.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;




@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
@Slf4j
public class EmployeeController {
    
    private final EmployeeRepository repository;

    @PostMapping
    public Employee add(@RequestBody Employee employee) {
        log.info("Employee add: {}", employee);
        return repository.addEmployee(employee);
    }
    
    @GetMapping
    public List<Employee> findAll() {
        log.info("find All Employee");
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Employee findById(@PathVariable("id") Long id) {
        log.info("Employee find: id={}", id);
        return repository.findById(id);
    }
     
    @GetMapping("/department/{departmentId}")
    public List<Employee> fingByDepartment(@PathVariable("departmentId") Long departmentId) {
        log.info("Employee find: departmenId={}", departmentId);
        return repository.findByDepartment(departmentId);
    }
    
}
