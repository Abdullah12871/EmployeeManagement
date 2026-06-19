package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Department;

public interface DepartmentRepository extends JpaRepository<Department,Integer> {
	Optional<Department> findById(int id);
	

@Query(value = "SELECT department_id, COUNT(*) FROM employees GROUP BY department_id",  nativeQuery = true)
List<Object[]> countByDeptNative();

}
