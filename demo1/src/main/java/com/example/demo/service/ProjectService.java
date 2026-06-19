package com.example.demo.service;

import com.example.demo.model.Project;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProjectService {

    List<Project> getAllProjects();

    Project getProjectById(int id);

    Project createProject(Project project);

    Project updateProject(int id, Project project);

    void deleteProject(int id);

	List<Project> getProjectsByEmployee(int employeeId);
	
	Page<Project> getProjects(Pageable pageable);
}