package com.mapping.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mapping.model.Student;
import com.mapping.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	private StudentService studentService;
	
	@GetMapping("/student/all")
	public Iterable<Student> getAll(){
		return studentService.getAll();
	}
	
	
	@PostMapping("/student/create")
	public Student create(@RequestBody Student user) {
		return studentService.create(user);
	}
}
