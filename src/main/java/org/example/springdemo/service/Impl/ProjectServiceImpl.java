package org.example.springdemo.service.Impl;

import lombok.RequiredArgsConstructor;
import org.example.springdemo.entity.Employee;
import org.example.springdemo.entity.Project;
import org.example.springdemo.repository.EmployeeRepository;
import org.example.springdemo.repository.ProjectRepository;
import org.example.springdemo.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;

    @Override
    public Project saveProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public Project getProjectById(int id) {
        return projectRepository.findById(id).orElse(null);
    }

    @Autowired
    private EmployeeRepository employeeRepository; // Need this to update employees

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public String deleteProject(Integer id) {
        Project project = projectRepository.findById(id).orElse(null);
        if (project != null) {
            // CRITICAL: Remove this project from all employees who are assigned to it
            // before deleting the project itself.
            for (Employee emp : project.getEmployees()) {
                emp.getProjects().remove(project);
                employeeRepository.save(emp); // Update the Join Table
            }
            projectRepository.delete(project);
            return "Project Deleted Successfully";
        }
        return "Project Not Found";
    }
}
