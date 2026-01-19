package com.example.Employee.Service;

import java.util.List;

import com.example.Employee.Entity.Employee;

public interface EmployeeService {
	Employee addEmployee(Employee employee);
	Employee getEmployeeById(long id);
	List<Employee> getAllActiveemployees();
	Employee updatEmployee(long id,Employee employee);
	void deleteEmployee(long id);

}
