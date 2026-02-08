package com.example.Model.Controller;

 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.*;

import com.example.Model.Entity.EmployeeEntity;
import com.example.Model.Service.EmployeeService;

import java.util.List; 
import java.util.Optional; 
 
@RestController 
@RequestMapping("/employees") 
 
 

public class EmployeeController {
	    @Autowired 
	    private EmployeeService employeeService; 
	 
	    @GetMapping 
	    public List<EmployeeEntity> getAllEmployees() { 
	        return employeeService.getAllEmployees(); 
	    } 
	 
	    @GetMapping("/{id}") 
	    public Optional<EmployeeEntity> getEmployeeById(@PathVariable int id) { 
	        return employeeService.getEmployeeById(id); 
	    } 
	 
	    @PostMapping 
	    public EmployeeEntity addEmployee(@RequestBody EmployeeEntity 
	employee) { 
	        return employeeService.addEmployee(employee); 
	    } 
	 
	    @PutMapping("/{id}") 
	    public EmployeeEntity updateEmployee(@PathVariable int id, 
	@RequestBody EmployeeEntity updatedEmployee) { 
	        return employeeService.updateEmployee(id, updatedEmployee); 
	    } 
	 
	    @DeleteMapping("/{id}") 
	    public String deleteEmployee(@PathVariable int id) { 
	        return employeeService.deleteEmployee(id); 
	    } 
	}
