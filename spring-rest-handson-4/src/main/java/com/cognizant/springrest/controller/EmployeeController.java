package com.cognizant.springrest.controller;

import com.cognizant.springrest.model.Employee;
import com.cognizant.springrest.service.EmployeeService;
import com.cognizant.springrest.exception.EmployeeNotFoundException;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping
    public List<Employee> getAll() {
        return service.getAllEmployees();
    }

    @PostMapping
    public Employee add(@RequestBody @Valid Employee emp) {
        return service.addEmployee(emp);
    }

    @PutMapping
    public void update(@RequestBody @Valid Employee emp) throws EmployeeNotFoundException {
        service.updateEmployee(emp);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) throws EmployeeNotFoundException {
        service.deleteEmployee(id);
    }
}