package com.example.demo.dto;

import java.util.List;

public class DepartmentDTO {

	private int id;
	private List<Integer> employeeIds;
	
	
	public DepartmentDTO() {
		super();
	}

	public DepartmentDTO(int id, List<Integer> employeeIds) {
		super();
		this.id = id;
		this.employeeIds = employeeIds;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public List<Integer> getEmployeeIds() {
		return employeeIds;
	}
	public void setEmployeeIds(List<Integer> employeeIds) {
		this.employeeIds = employeeIds;
	}
	
	
}
