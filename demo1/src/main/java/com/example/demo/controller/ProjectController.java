package com.example.demo.controller;

import com.example.demo.model.Project;
import com.example.demo.service.ProjectService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    // GET ALL
    @GetMapping
    public List<Project> getAllProjects() {
        return service.getAllProjects();
    }

    //  GET BY ID
    @GetMapping("/{id}")
    public Project getProject(@PathVariable int id) {
        return service.getProjectById(id);
    }

    //  CREATE
    @PostMapping
    public Project createProject(@Valid @RequestBody Project project) {
        return service.createProject(project);
    }

    //  UPDATE
    @PutMapping("/{id}")
    public Project updateProject(@Valid @PathVariable int id,
                                 @RequestBody Project project) {
        return service.updateProject(id, project);
    }

    //  DELETE
    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable int id) {
        service.deleteProject(id);
        return "Project deleted";
    }
    
 //  Projects by Employee
    @GetMapping("/employee/{empId}")
    public List<Project> getProjectsByEmployee(@PathVariable int empId) {
        return service.getProjectsByEmployee(empId);
    }
    

@GetMapping("/paging")
public List<Project> getProjects(Pageable pageable) {
    return service.getProjects(pageable).getContent();
}

    
    
}