package com.example.demo.controller;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.dto.EmployeeRequestDTO;
import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    //  Constructor Injection (BEST PRACTICE)
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    
    @GetMapping("/paging")
    public Page<Employee>getEmployees(@PageableDefault(
    		page=0,
    		size=5,
    		sort="name",
    		direction=Sort.Direction.ASC
    		)Pageable pageable){
    	return employeeService.getEmployees(pageable);
    }
    

	@GetMapping("/dto")
	public ResponseEntity<List<EmployeeDTO>> getAllEmployeeDTOs() {
	    return new ResponseEntity<>( employeeService.getAllEmployeeDTOs(), HttpStatus.FOUND);
	}


    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable int id) {
        return employeeService.getEmployeeById(id);
    }
    
    @GetMapping("/dto/{id}")
    public EmployeeDTO getEmployeeDTO(@PathVariable int id) {
    	return employeeService.getEmployeeDTOById(id);
    }
    
    @PostMapping
    public ResponseEntity<Employee> addEmployee(@Valid @RequestBody Employee employee) {
        return new ResponseEntity<> (employeeService.addEmployee(employee),HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable int id,
                                   @Valid @RequestBody Employee employee) {
        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return "Deleted successfully";
    }
    
//   Employees by Department
    @GetMapping("/department/{deptId}")
    public List<Employee> getEmployeesByDepartment(@PathVariable int deptId) {
        return employeeService.getEmployeesByDepartment(deptId);
    }

//    //  Employees by Project
    @GetMapping("/project/{projectId}")
    public List<Employee> getEmployeesByProject(@PathVariable int projectId) {
        return employeeService.getEmployeesByProject(projectId);
    }
    

	@PostMapping("/dto")
	public EmployeeDTO addEmployeeDTO(@Valid @RequestBody EmployeeRequestDTO dto) {
	    return employeeService.addEmployeeDTO(dto);
	}
	
	@PutMapping("/dto/{id}") EmployeeDTO updateEmployeeDTO(@PathVariable int id,
	                                  @Valid @RequestBody EmployeeRequestDTO dto) {
	    return employeeService.updateEmployeeDTO(id, dto);
	}
	
	// ------- Derived Queries
	@GetMapping ("/department-name/{name}")
		public List<Employee> getByDepartmentName(@PathVariable String name){
		return employeeService.getEmployeesByDepartmentName(name);
	}
	@GetMapping ("/email-keyword/{keyword}")
	public List<Employee> getByEmailKeyword(@PathVariable String keyword){
		return employeeService.getEmployeesByEmailContaining(keyword);
	}
	    
	@GetMapping("/empname-by-dept/{deptName}")
	public List<String>getEmployeeNameByDepartment(@PathVariable String deptName){
		return employeeService.getEmployeeNameByDept(deptName);
	}
}