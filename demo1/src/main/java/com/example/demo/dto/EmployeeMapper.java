package com.example.demo.dto;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.demo.model.Department;
import com.example.demo.model.Employee;
import com.example.demo.model.Project;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.ProjectRepository;

@Component
public class EmployeeMapper {
//	ENtity to DTO
	
	private final DepartmentRepository departmentRepository;
	private final ProjectRepository projectRepository;
	
	
	public EmployeeMapper(DepartmentRepository departmentRepository, ProjectRepository projectRepository) {
		this.departmentRepository = departmentRepository;
		this.projectRepository = projectRepository;
}

	public EmployeeDTO toDTO(Employee employee) {
		
		EmployeeDTO dto= new EmployeeDTO();
		
		dto.setId(employee.getId());
		dto.setEmail(employee.getEmail());
		dto.setName(employee.getName());
		
		if(employee.getDepartment()!=null) {
			dto.setDepartmentId(employee.getDepartment().getId());
		}
		else {
			dto.setDepartmentId(-1);
		}
//		dto.setDepartmentId(employee.getDepartment().getId());
		
//		lst of project ids

	    if (employee.getProjects() != null) {
	       dto.setProjectIds(
	            employee.getProjects()
	                .stream()
	                    .map(p -> p.getId())
	                        .collect(Collectors.toList())
	            );
		}
		return dto;
	}
	
	public List<EmployeeDTO> toDTOList(List<Employee>employees){
		return employees.stream()
				.map(this :: toDTO)
				.collect(Collectors.toList());
	}
	
//	REQUEST DTO to ENTITY
	public Employee toEntity(EmployeeRequestDTO dto) {
		Employee employee= new Employee();
		
		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		
//		Set Department
		if(dto.getDepartmentId()!=0) {
			Department department= departmentRepository
					.findById(dto.getDepartmentId())
					.orElseThrow( ()->new RuntimeException("Department not found"));
		employee.setDepartment(department);
		}
		
//		Set Project
		if(dto.getProjectIds()!=null) {
			List<Project> projects= projectRepository
					.findAllById(dto.getProjectIds());
			employee.setProjects(projects);
		}
		
		return employee;
	}
	

    //  UPDATE (important)
    public void updateEntity(EmployeeRequestDTO dto, Employee employee) {

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());

        if (dto.getDepartmentId() != 0) {
            Department department = departmentRepository
                    .findById(dto.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            employee.setDepartment(department);
        }

        if (dto.getProjectIds() != null) {
            List<Project> projects = projectRepository.findAllById(dto.getProjectIds());
            employee.setProjects(projects);
        }
    }
}

	
