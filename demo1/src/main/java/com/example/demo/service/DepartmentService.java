package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.demo.model.Department;
import com.example.demo.model.Project;

public interface DepartmentService {
	 Department getDepartmentById(int id);
	  
	 Department createDepartment(Department department);
	List<Department> getAllDepartments();
	
	Page<Department> getDepartments(Pageable pageable);
	
	List<Object[]> getByDepartmentGroup();

}
