package com.example.Employee.Service;

import java.security.PrivateKey;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Employee.Entity.Employee;
import com.example.Employee.Entity.EmployeeStatus;
import com.example.Employee.Repository.EmployeeRepository;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	@Autowired
	private EmployeeRepository repository;

	@Override
	public Employee addEmployee(Employee employee) {
		if (repository.findByEmail(employee.getEmail()).isPresent()) {
		    throw new RuntimeException("Email already exists");
		}
		employee.setStatus(EmployeeStatus.ACTIVE);
		return repository.save(employee);
		
	}

	@Override
	public Employee getEmployeeById(long id) {
		return repository.findById(id)
				.orElseThrow(()->new RuntimeException("Employee not found"));
	}

	@Override
	public List<Employee> getAllActiveemployees() {
		// TODO Auto-generated method stub
		return repository.findByStatus(EmployeeStatus.ACTIVE);
	}

	@Override
	public Employee updatEmployee(long id, Employee employee) {
		Employee emp=getEmployeeById(id);
		emp.setName(employee.getName());
		emp.setEmail(employee.getEmail());
		emp.setDepartment(employee.getDepartment());
		emp.setSalary(employee.getSalary());
		return repository.save(emp);
	}

	@Override
	public void deleteEmployee(long id) {
		Employee employee=getEmployeeById(id);
		employee.setStatus(EmployeeStatus.INACTIVE);
		repository.save(employee);
		
	}



}
