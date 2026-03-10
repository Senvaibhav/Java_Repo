package org.example.springdemo.service;

import org.example.springdemo.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Integer addEmployee(Employee employee);

    Integer addEmployee(Employee employee, Integer addressId);

    Employee getEmployeeByEmailAndPhoneNo(String email, Long phoneNo);

    Employee getEmployeeByQuery(String email, Long phoneNo);

    Employee findEmployeeByEmployeeId(Integer id);

    String assignProjectToEmployee(Integer employeeId, Integer projectId);

    List<Employee> getAllEmployees();
    Employee updateEmployee(Integer id, Employee employee);
    String deleteEmployee(Integer id);
}