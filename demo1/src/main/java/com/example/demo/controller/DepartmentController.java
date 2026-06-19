package com.example.demo.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Department;
import com.example.demo.model.Project;
import com.example.demo.service.DepartmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
	
	private DepartmentService departmentService;
	

	public DepartmentController(DepartmentService departmentService) {
		this.departmentService = departmentService;
	}

	@PostMapping()
	public Department createDepartment(@Valid @RequestBody Department department) {
		return departmentService.createDepartment(department);
	}


	@GetMapping("/{id}")
	public Department getDepartment(@PathVariable int id) {
	    return departmentService.getDepartmentById(id);
	}
	
	@GetMapping()
	public List<Department> getAllDepartment() {
	    return departmentService.getAllDepartments();
	}

	@GetMapping("/paging")
	public Page<Department> getEmployees(Pageable pageable) {
		return departmentService.getDepartments(pageable);
	}
	
	@GetMapping("/groupby-dept")
	public List<Object[]> getByDepartmentGroup(){
		return departmentService.getByDepartmentGroup();
		}

}
