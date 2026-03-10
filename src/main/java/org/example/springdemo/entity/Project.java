package org.example.springdemo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "employees") // Prevents infinite loop in logs
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer project_id;
    private String project_name;
    private double budget;

    @ManyToMany(mappedBy = "projects")
    @JsonIgnore
    private List<Employee> employees = new ArrayList<>();
}