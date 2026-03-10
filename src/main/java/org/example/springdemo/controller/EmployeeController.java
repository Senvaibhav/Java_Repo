package org.example.springdemo.controller;

import lombok.RequiredArgsConstructor;
import org.example.springdemo.dto.ResponseStructure;
import org.example.springdemo.entity.Employee;
import org.example.springdemo.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/employee")
    public ResponseEntity<ResponseStructure<Integer>> addEmployee(@RequestBody Employee employee,
                                                                  @RequestParam(required = false) Integer addressId) {
        Integer id;
        // Logic: Use the method that links address if ID is provided, otherwise just save employee
        if (addressId != null) {
            id = employeeService.addEmployee(employee, addressId);
        } else {
            id = employeeService.addEmployee(employee);
        }

        ResponseStructure<Integer> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.CREATED.value());
        structure.setMessage("Employee Saved Successfully");
        structure.setData(id);

        return new ResponseEntity<>(structure, HttpStatus.CREATED);
    }


    //Fetching the data
    @GetMapping("/employee/{id}")
    public ResponseEntity<ResponseStructure<Employee>> getEmployee(@PathVariable Integer id) {
        Employee employee = employeeService.findEmployeeByEmployeeId(id);

        ResponseStructure<Employee> structure = new ResponseStructure<>();
        if (employee != null) {
            structure.setStatusCode(HttpStatus.OK.value());
            structure.setMessage("Employee Found");
            structure.setData(employee);
            return new ResponseEntity<>(structure, HttpStatus.OK);
        } else {
            structure.setStatusCode(HttpStatus.NOT_FOUND.value());
            structure.setMessage("Employee Not Found");
            return new ResponseEntity<>(structure, HttpStatus.NOT_FOUND);
        }
    }



    // ... existing methods

    @GetMapping("/employees")
    public ResponseEntity<ResponseStructure<List<Employee>>> getAllEmployees() {
        ResponseStructure<List<Employee>> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("All Employees Fetched");
        structure.setData(employeeService.getAllEmployees());

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }

    @PutMapping("/employee/{id}")
    public ResponseEntity<ResponseStructure<Employee>> updateEmployee(@PathVariable Integer id, @RequestBody Employee employee) {
        Employee updated = employeeService.updateEmployee(id, employee);
        ResponseStructure<Employee> structure = new ResponseStructure<>();

        if (updated != null) {
            structure.setStatusCode(HttpStatus.OK.value());
            structure.setMessage("Employee Updated");
            structure.setData(updated);
            return new ResponseEntity<>(structure, HttpStatus.OK);
        } else {
            structure.setStatusCode(HttpStatus.NOT_FOUND.value());
            structure.setMessage("Employee Not Found");
            structure.setData(null);
            return new ResponseEntity<>(structure, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/employee/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteEmployee(@PathVariable Integer id) {
        String result = employeeService.deleteEmployee(id);
        ResponseStructure<String> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage(result);
        structure.setData(result);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }
}