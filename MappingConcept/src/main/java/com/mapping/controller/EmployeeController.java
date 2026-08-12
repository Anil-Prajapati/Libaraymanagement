package com.mapping.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mapping.model.Employee;
import com.mapping.service.EmployeeService;

@RestController
public class EmployeeController {


	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping("/employee/all")
	public Iterable<Employee> getAll(){
		return employeeService.getAll();
	}
	
	
	@PostMapping("/employee/create")
	public Employee create(@RequestBody Employee employee) {
		return employeeService.create(employee);
	}
}
