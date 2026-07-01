package com.cognizant.springrest.dao;

import com.cognizant.springrest.model.Employee;
import com.cognizant.springrest.exception.EmployeeNotFoundException;

import java.util.List;

public interface EmployeeDao {

    List<Employee> getAllEmployees();

    Employee addEmployee(Employee emp);

    void updateEmployee(Employee emp) throws EmployeeNotFoundException;

    void deleteEmployee(int id) throws EmployeeNotFoundException;
}