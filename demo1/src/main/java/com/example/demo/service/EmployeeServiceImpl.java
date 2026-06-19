package com.example.demo.service;


import com.example.demo.dto.EmployeeDTO;
import com.example.demo.dto.EmployeeMapper;
import com.example.demo.dto.EmployeeRequestDTO;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper mapper;

    //  Constructor Injection
    public EmployeeServiceImpl(EmployeeRepository employeeRepository, EmployeeMapper mapper) {
        this.employeeRepository = employeeRepository;
        this.mapper= mapper;
    }

    // GET ALL
    @Override
    @Cacheable("employeeList")
    public List<Employee> getAllEmployees() {
    	System.out.println("Fetching all employees from DB...");
        return employeeRepository.findAll();
    }

    @Override
    public List<EmployeeDTO> getAllEmployeeDTOs(){
    	List<Employee> employees = employeeRepository.findAll();
    	return mapper.toDTOList(employees);
    }

    @Override
    public EmployeeDTO getEmployeeDTOById(int id) {
    	Employee employee = employeeRepository. findById(id)
    			.orElseThrow(()->
    			new ResourceNotFoundException("Employee not found with id:"+id));
    	
    	return mapper.toDTO(employee);    
    	}
    
    //  GET BY ID
    @Override
    @Cacheable(value="employees", key ="#id")
    public Employee getEmployeeById(int id) {
//        return employeeRepository.findById(id).orElse(null);
    	System.out.println("Fetching from DB...");
    	return employeeRepository.findById(id).
    			orElseThrow(()-> new ResourceNotFoundException("Employee not found with given id: "+id));
    }

    //  CREATE
    @Override
    @CacheEvict(value = "employeeList", allEntries = true)
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    //  UPDATE
    @Override
    @CachePut(value = "employees", key = "#id")
    public Employee updateEmployee(int id, Employee updatedEmployee) {
        Employee existingEmployee = employeeRepository.findById(id).orElse(null);

        if (existingEmployee != null) {
            existingEmployee.setName(updatedEmployee.getName());
            existingEmployee.setEmail(updatedEmployee.getEmail());

            return employeeRepository.save(existingEmployee);
        }
        return null;
    }

    //  DELETE
    @Override
    @CacheEvict(value = "employees", key = "#id")
    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
    
    @Override
    public List<Employee> getEmployeesByDepartment(int deptId) {
        return employeeRepository.findByDepartmentId(deptId);
    }

    @Override
    public List<Employee> getEmployeesByProject(int projectId) {
        return employeeRepository.findByProjectsId(projectId);
    }
    

	@Override
	public EmployeeDTO addEmployeeDTO(EmployeeRequestDTO dto) {
	    Employee employee = mapper.toEntity(dto);
	    return mapper.toDTO(employeeRepository.save(employee));
	}
	
	@Override
	public EmployeeDTO updateEmployeeDTO(int id, EmployeeRequestDTO dto) {
	
	    Employee existing = employeeRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));
	
	    mapper.updateEntity(dto, existing);
	
	    return mapper.toDTO(employeeRepository.save(existing));
	}

	@Override 
	public Page<Employee> getEmployees(Pageable pageable){
		return employeeRepository.findAll(pageable);
		}

	@Override
	public List<Employee> getEmployeesByDepartmentName(String name) {
		return employeeRepository.findByDepartmentName(name);
	}

	@Override
	public List<Employee> getEmployeesByEmailContaining(String keyword) {
		return employeeRepository.findByEmailContaining(keyword);
	}

	@Override
	public List<String> getEmployeeNameByDept(String dept) {
		return employeeRepository.findByDeptNameJPQL(dept);
	}
}