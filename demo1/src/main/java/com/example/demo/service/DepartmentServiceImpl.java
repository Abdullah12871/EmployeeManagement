package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.model.Department;
import com.example.demo.model.Employee;
import com.example.demo.model.Project;
import com.example.demo.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {
	private DepartmentRepository departmentRepository;
	
		
	public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
			this.departmentRepository = departmentRepository;
		}


    @Override
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }


	public Department getDepartmentById(int id) {
	    return departmentRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
	}

	
    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }


	@Override
	public Page<Department> getDepartments(Pageable pageable) {
		// TODO Auto-generated method stub
		return departmentRepository.findAll(pageable);
	}


	@Override
	public List<Object[]> getByDepartmentGroup() {
		return departmentRepository.countByDeptNative();
		}

    
}
