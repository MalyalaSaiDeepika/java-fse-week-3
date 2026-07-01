package com.cognizant.springrest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cognizant.springrest.dao.EmployeeDao;
import com.cognizant.springrest.exception.EmployeeNotFoundException;
import com.cognizant.springrest.model.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeDao employeeDao;

    @Override
    public List<Employee> getAllEmployees() {
        return employeeDao.getAllEmployees();
    }

    @Override
    public Employee addEmployee(Employee emp) {
        return employeeDao.addEmployee(emp);
    }

    @Override
    public void updateEmployee(Employee emp) throws EmployeeNotFoundException {
        employeeDao.updateEmployee(emp);
    }

    @Override
    public void deleteEmployee(int id) throws EmployeeNotFoundException {
        employeeDao.deleteEmployee(id);
    }
}