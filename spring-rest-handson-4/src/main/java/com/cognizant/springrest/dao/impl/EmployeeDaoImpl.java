package com.cognizant.springrest.dao.impl;

import com.cognizant.springrest.dao.EmployeeDao;
import com.cognizant.springrest.exception.EmployeeNotFoundException;
import com.cognizant.springrest.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

    private static List<Employee> employeeList = new ArrayList<>();

    static {
        employeeList.add(new Employee());
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeList;
    }

    @Override
    public Employee addEmployee(Employee emp) {
        employeeList.add(emp);
        return emp;
    }

    @Override
    public void updateEmployee(Employee emp) throws EmployeeNotFoundException {
        for (Employee e : employeeList) {
            if (e.getId().equals(emp.getId())) {
                e.setName(emp.getName());
                e.setSalary(emp.getSalary());
                e.setPermanent(emp.getPermanent());
                e.setDateOfBirth(emp.getDateOfBirth());
                e.setDepartment(emp.getDepartment());
                e.setSkills(emp.getSkills());
                return;
            }
        }
        throw new EmployeeNotFoundException("Employee not found");
    }

    @Override
    public void deleteEmployee(int id) throws EmployeeNotFoundException {
        boolean removed = employeeList.removeIf(e -> e.getId() == id);
        if (!removed) {
            throw new EmployeeNotFoundException("Employee not found");
        }
    }
}