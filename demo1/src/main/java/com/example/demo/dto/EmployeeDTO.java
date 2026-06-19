package com.example.demo.dto;

import java.util.List;

public class EmployeeDTO {

	private int id;
	private String email;
	private String name;
//	private String departmentName;
//	private List<String> projectNames;
	
	private int departmentId;
	private List<Integer> projectIds;
	
	
	public EmployeeDTO() {
		super();
	}
	

	
	public EmployeeDTO(int id, String email, String name, int departmentId, List<Integer> projectIds) {
		super();
		this.id = id;
		this.email = email;
		this.name = name;
		this.departmentId = departmentId;
		this.projectIds = projectIds;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getDepartmentId() {
		return departmentId;
	}
	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}
	public List<Integer> getProjectIds() {
		return projectIds;
	}
	public void setProjectIds(List<Integer> projectIds) {
		this.projectIds = projectIds;
	}
	
	
	
}
