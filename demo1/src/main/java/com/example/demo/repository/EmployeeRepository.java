package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
//	Derived Queries
//	List<Employee> findByDepartmentId(int departmentId);
	
	List<Employee> findByProjectsId(int projectId);

//	List<Employee> findByDepartmentDeptId(int deptId);
	List<Employee> findByDepartmentId(int deptId);
	
//	List<Employee> findByEmployeesId(int deptId);
	

//	Derived queries
	List<Employee> findByDepartmentName(String name);
	List<Employee> findByEmailContaining(String keyword);
	
//	JQPL
	@Query("Select e.name from Employee e where e.department.name=:deptName ")
	List<String>findByDeptNameJPQL(String deptName);
}