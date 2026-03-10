package org.example.springdemo.service.Impl;

import lombok.RequiredArgsConstructor;
import org.example.springdemo.entity.Address;
import org.example.springdemo.entity.Employee;
import org.example.springdemo.entity.Project;
import org.example.springdemo.repository.AddressRepository;
import org.example.springdemo.repository.EmployeeRepository;
import org.example.springdemo.repository.ProjectRepository;
import org.example.springdemo.service.EmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final AddressRepository addressRepository; // Direct repository injection breaks circular dependency
    private final ProjectRepository projectRepository;

    @Override
    @Transactional
    public Integer addEmployee(Employee employee) {
        // Standard save for an employee without pre-existing relations
        return employeeRepository.save(employee).getId();
    }

    @Override
    @Transactional
    public Integer addEmployee(Employee employee, Integer addressId) {
        // Fetch existing address directly from repository
        Address address = addressRepository.findById(addressId).orElse(null);

        if (Objects.nonNull(address)) {
            // Use the helper method in Employee entity to sync both sides of the relationship
            employee.addAddress(address);
            return employeeRepository.save(employee).getId();
        }
        return null;
    }

    /**
     * Implementation of Many-to-Many project assignment logic.
     * Overrides the method added to the EmployeeService interface.
     */
    @Override
    @Transactional
    public String assignProjectToEmployee(Integer employeeId, Integer projectId) {
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        Project project = projectRepository.findById(projectId).orElse(null);

        if (employee != null && project != null) {
            // Employee is the owner of the relationship, so we update the employee's project list
            employee.getProjects().add(project);
            employeeRepository.save(employee);
            return "Project Assigned Successfully to: " + employee.getEmployeeName();
        }
        return "Assignment Failed: Employee or Project not found";
    }

    @Override
    public Employee getEmployeeByEmailAndPhoneNo(String email, Long phoneNo) {
        // Utilizes the derived query method from the repository
        return employeeRepository.findByEmailIdAndPhoneNo(email, phoneNo).orElse(null);
    }

    @Override
    public Employee getEmployeeByQuery(String email, Long phoneNo) {
        // Utilizes the custom JPQL @Query defined in the repository
        return employeeRepository.findByCustomQuery(email, phoneNo).orElse(null);
    }

    @Override
    public Employee findEmployeeByEmployeeId(Integer id) {
        // Standard lookup for internal or controller use
        return employeeRepository.findById(id).orElse(null);
    }



    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee updateEmployee(Integer id, Employee updatedEmployee) {
        Employee existingEmployee = employeeRepository.findById(id).orElse(null);
        if (existingEmployee != null) {
            // Update fields (excluding ID and relationships usually)
            existingEmployee.setEmployeeName(updatedEmployee.getEmployeeName());
            existingEmployee.setSalary(updatedEmployee.getSalary());
            existingEmployee.setPhoneNo(updatedEmployee.getPhoneNo());
            existingEmployee.setEmailId(updatedEmployee.getEmailId());

            return employeeRepository.save(existingEmployee);
        }
        return null;
    }

    @Override
    public String deleteEmployee(Integer id) {
        Employee employee = employeeRepository.findById(id).orElse(null);
        if (employee != null) {
            // Note: Address is orphanRemoval=true, so it deletes automatically.
            // Passport is Cascade.ALL, so it deletes automatically.
            // Project is ManyToMany. We must just ensure the link is broken,
            // but typically Hibernate handles the Join Table removal if mapped correctly.

            employeeRepository.delete(employee);
            return "Employee Deleted Successfully";
        }
        return "Employee Not Found";
    }
}