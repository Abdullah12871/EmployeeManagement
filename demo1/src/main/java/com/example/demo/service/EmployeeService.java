package com.example.demo.service;


import com.example.demo.dto.EmployeeDTO;
import com.example.demo.dto.EmployeeRequestDTO;
import com.example.demo.model.Employee;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee getEmployeeById(int id);

    Employee addEmployee(Employee employee);

    Employee updateEmployee(int id, Employee employee);

    void deleteEmployee(int id);

	List<Employee> getEmployeesByDepartment(int deptId);
    
//    List<Employee> getEmployeesByDepartment(int deptId);

    List<Employee> getEmployeesByProject(int projectId);
    
    List<EmployeeDTO> getAllEmployeeDTOs();
    EmployeeDTO getEmployeeDTOById(int id);
    
    EmployeeDTO addEmployeeDTO(EmployeeRequestDTO dto);
    EmployeeDTO updateEmployeeDTO(int id,EmployeeRequestDTO dto);

    Page <Employee> getEmployees(Pageable pageable);
    
    List<Employee> getEmployeesByDepartmentName(String name);
    List<Employee> getEmployeesByEmailContaining(String keyword);
    
    List<String> getEmployeeNameByDept(String dept);
    
}