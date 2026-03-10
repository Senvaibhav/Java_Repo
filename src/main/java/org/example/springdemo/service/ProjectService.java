package org.example.springdemo.service;

import org.example.springdemo.entity.Project;

import java.util.List;

public interface ProjectService {
    Project saveProject(Project project);
    Project getProjectById(int id);

    List<Project> getAllProjects();
    String deleteProject(Integer id);
}
