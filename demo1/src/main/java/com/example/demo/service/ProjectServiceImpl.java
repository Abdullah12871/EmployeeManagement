package com.example.demo.service;

import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.model.Project;
import com.example.demo.repository.ProjectRepository;
import com.example.demo.service.ProjectService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository repository;

    public ProjectServiceImpl(ProjectRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Project> getAllProjects() {
        return repository.findAll();
    }


	@Override
	public Project getProjectById(int id) {
	    return repository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
	}


    @Override
    public Project createProject(Project project) {
        return repository.save(project);
    }

    @Override
    public Project updateProject(int id, Project updated) {
        Project existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(updated.getName());
            return repository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteProject(int id) {
        repository.deleteById(id);
    }
    

@Override
public List<Project> getProjectsByEmployee(int employeeId) {
    return repository.findByEmployeesId(employeeId);
}

@Override
public Page<Project> getProjects(Pageable pageable) {
	return repository.findAll(pageable);
}

}