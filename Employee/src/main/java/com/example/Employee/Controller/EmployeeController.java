package com.example.Employee.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Employee.Entity.Employee;
import com.example.Employee.Service.EmployeeServiceImpl;

@RestController
public class EmployeeController {
	@Autowired
	private EmployeeServiceImpl serviceImpl;
	
	@PostMapping("/add")
	public Employee addEmployee(@RequestBody Employee employee) {
		return serviceImpl.addEmployee(employee);
		
	}
	@GetMapping("/get/{id}")
	public Employee getEmployeeById(@PathVariable long id) {
		return serviceImpl.getEmployeeById(id);
		
	}
	@GetMapping("/getAll")
	public List<Employee> getAllEmployees(){
		return serviceImpl.getAllActiveemployees();
		
	}
	@PutMapping("/edit/{id}")
	public Employee editEmployee(@PathVariable long id, @RequestBody Employee employee) {
		return serviceImpl.updatEmployee(id, employee);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteEmployee(@PathVariable long id) {
		serviceImpl.deleteEmployee(id);
	}

}
