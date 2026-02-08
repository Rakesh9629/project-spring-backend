package com.example.Model.Service;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service;

import com.example.Model.Entity.EmployeeEntity;
import com.example.Model.Repo.EmployeeRepo;

import java.util.List; 
import java.util.Optional; 
 
@Service 
public class EmployeeService { 

	 
	    @Autowired 
	    private EmployeeRepo employeeRepo; 
	 
	    public List<EmployeeEntity> getAllEmployees() { 
	        return employeeRepo.findAll(); 
	    } 
	 
	    public Optional<EmployeeEntity> getEmployeeById(int id) { 
	        return employeeRepo.findById(id); 
	    } 
	 
	    public EmployeeEntity addEmployee(EmployeeEntity employee) { 
	        return employeeRepo.save(employee); 
	    } 
	 
	    public EmployeeEntity updateEmployee(int id, EmployeeEntity 
	updatedEmployee) { 
	        return employeeRepo.findById(id).map(employee -> { 
	            employee.setName(updatedEmployee.getName()); 
	            employee.setDesignation(updatedEmployee.getDesignation()); 
	            employee.setSalary(updatedEmployee.getSalary()); 
	            return employeeRepo.save(employee); 
	        }).orElse(null); 
	    } 
	 
	    public String deleteEmployee(int id) { 
	        if (employeeRepo.existsById(id)) { 
	            employeeRepo.deleteById(id); 
	            return "Employee with ID " + id + " deleted successfully."; 
	        } else { 
	            return "Employee ID " + id + " does not exist."; 
	        } 
	    } 
	} 

	
