package com.example.demo.model;



import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity   //  Marks as DB table
@Table(name = "employees")
public class Employee {

    @Id   //  Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    
    @NotBlank(message= "Name is required")
    @Size (min = 2, max=50, message="Name must be between 2 and 50 characters")
	private String name;
    

    @NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
    private String email;
	
	
//	@JsonBackReference

	@ManyToOne
	@JoinColumn(name = "department_id")
	@JsonIgnoreProperties("employees")
	private Department department;
	
	@ManyToMany
	@JoinTable(name="employee_project",
	joinColumns =@JoinColumn(name="employee_id"),
	inverseJoinColumns= @JoinColumn(name="project_id"))
//	@JsonIgnore
	@JsonIgnoreProperties("employees")
	private List<Project>projects;
	
	
	public List<Project> getProjects() {
		return projects;
	}
	
	public void setProjects(List<Project> projects) {
		this.projects = projects;
	}
	
//	JPA always links to the PRIMARY KEY of the referenced entity
//	Many employees belong to ONE department

	

	public Employee() {
//		super();
	}

	public Employee(int id, String name, String email, List<Project> projects, Department department) {
	super();
	this.id = id;
	this.name = name;
	this.email = email;
	this.projects = projects;
	this.department = department;
}

	public Department getDepartment() {
		return department;
	}
	
	public void setDepartment(Department department) {
		this.department = department;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
}
