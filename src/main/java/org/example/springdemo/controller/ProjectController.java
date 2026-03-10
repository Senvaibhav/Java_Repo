package org.example.springdemo.controller;

import lombok.RequiredArgsConstructor;
import org.example.springdemo.dto.ResponseStructure;
import org.example.springdemo.entity.Project;
import org.example.springdemo.service.EmployeeService;
import org.example.springdemo.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;
    private final EmployeeService employeeService; // Injected to handle the bridge logic

    @PostMapping("/project")
    public ResponseEntity<ResponseStructure<Project>> createProject(@RequestBody Project project) {
        Project savedProject = projectService.saveProject(project);

        ResponseStructure<Project> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.CREATED.value());
        structure.setMessage("Project Created Successfully");
        structure.setData(savedProject);

        return new ResponseEntity<>(structure, HttpStatus.CREATED);
    }

    /**
     * Endpoint to link an Employee and a Project
     * URL: PUT http://localhost:8080/api/v1/project/assign?empId=1&projId=1
     */
    @PutMapping("/project/assign")
    public ResponseEntity<ResponseStructure<String>> assignProject(
            @RequestParam Integer empId,
            @RequestParam Integer projId) {

        // We use the new logic we added to EmployeeServiceImpl
        String result = employeeService.assignProjectToEmployee(empId, projId);

        ResponseStructure<String> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage(result);
        structure.setData(result);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }

    @GetMapping("/project/{id}")
    public ResponseEntity<ResponseStructure<Project>> getProject(@PathVariable Integer id) {
        Project project = projectService.getProjectById(id);
        ResponseStructure<Project> structure = new ResponseStructure<>();

        if(project != null) {
            structure.setStatusCode(HttpStatus.OK.value());
            structure.setMessage("Project Found");
            structure.setData(project);
            return new ResponseEntity<>(structure, HttpStatus.OK);
        }
        structure.setStatusCode(HttpStatus.NOT_FOUND.value());
        structure.setMessage("Project Not Found");
        return new ResponseEntity<>(structure, HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/project/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteProject(@PathVariable Integer id) {
        String result = projectService.deleteProject(id);

        ResponseStructure<String> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage(result);
        structure.setData(result);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }
}