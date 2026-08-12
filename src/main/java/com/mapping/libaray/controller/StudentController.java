package com.mapping.libaray.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapping.libaray.model.Student;
import com.mapping.libaray.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/students")
@Transactional
@Tag(name="Student Controller", description = "THIS IS THE STUDENT CONTROLLER HERE TO PERFORM THE OPERATION IN THIS API's")
public class StudentController {

	@Autowired
	private StudentService studentService;

	@Operation(summary = "THIS IS THE GET ALL METHOD HERE", description = "THIS METHOD ALLOW TO ACCESS ONLY ADMIN")
	@SecurityRequirement(name= "Bearer Authentication")
	@PreAuthorize("hasAnyRole('Admin')")
	@GetMapping("/all")
	@Cacheable(value = "students")
	public Iterable<Student> getAll() {
		return studentService.getAll();
	}

	
	@Operation(summary = "THIS METHOD IS BELONG TO GET DETAILS USING ID", description = "USING ID TO GET THE DETAILS THIS ONLY ADMIN ACCESS")
	@SecurityRequirement(name="Bearer Authentication")
	@PreAuthorize("hasAnyRole('Admin')")
	@GetMapping("/ids/{id}")
	@Cacheable(value = "student", key = "#id")
	public Student getStudent(@PathVariable("id") int id) {
		return studentService.getStudent(id);
	}

	@Operation(summary = "THIS IS THE REGISTRATION METHOD HERE", description = "HERE IS NOT ADD ANY SECURITY TO DO THE ANY ONE")
	@PostMapping("/create")
	public Student create(@RequestBody Student student) {
		return studentService.create(student);
	}

	@Operation(summary = "THIS IS THE UPDATE METHOD HERE", description = "THIS METHOD ALLOW TO ACCESS  ADMIN AND USER")
	@SecurityRequirement(name= "Bearer Authentication")
	@PreAuthorize("hasAnyRole('Admin','User')")
	@PutMapping("updating/{id}/{email}/{contact}")
	@CachePut(value = "students", key = "#id + '-' + #email+ '-' +#contact")
	public Student update(@PathVariable("id") int id, @PathVariable("email") String email,
			@PathVariable("contact") long contact) {
		
		return studentService.update(id, email, contact);
	}

	@Operation(summary = "THIS IS THE DELETE METHOD HERE", description = "THIS METHOD ALLOW TO ACCESS ONLY ADMIN")
	@SecurityRequirement(name= "Bearer Authentication")
	@PreAuthorize("hasAnyRole('Admin')")
	@DeleteMapping("/{id}")
	@CacheEvict(value = "students", key = "#id")
	public void delete(@PathVariable("id") int id) {
		studentService.delete(id);
	}

	
	@Operation(summary = "THIS IS THE GET THE DETAILS USING NAME", description = "THIS METHOD ALLOW TO ACCESS ONLY ADMIN")
	@SecurityRequirement(name= "Bearer Authentication")
	@PreAuthorize("hasAnyRole('Admin')")
	@GetMapping("/names/{name}")
	@Cacheable(value="students", key = "#name")
	public Student findByName(@PathVariable("name") String name) {

		return studentService.findByName(name);
	}

	@Operation(summary = "THIS IS THE GET THE DETAILS USING EMAIL AND NAME METHOD HERE", description = "THIS METHOD ALLOW TO ACCESS  ADMIN AND USER")
	@SecurityRequirement(name= "Bearer Authentication")
	@PreAuthorize("hasAnyRole('Admin','User')")
	@GetMapping("/student/{email}/{name}")
	@Cacheable(value = "students", key = "#email + '-' + #name")
	public List<Student> getEmail(@PathVariable("email") String email, @PathVariable("name") String name) {

		return studentService.getEmailStudent(email, name);
	}

	
	@Operation(summary = "THIS IS THE COUNT METHOD USING NAME", description = "THIS METHOD ALLOW TO ACCESS  ADMIN")
	@SecurityRequirement(name= "Bearer Authentication")
	@PreAuthorize("hasAnyRole('Admin')")
	@GetMapping("/count/{name}")
	public double countByName(@PathVariable("name") String name) {

		return studentService.countByStudentName(name);
	}

	@Operation(summary = "THIS IS THE ACTIVE METHOD USING NAME", description = "USING THIS METHOD TO CHECK THE USER AND ADMIN IS ACTIVE OR NOT IF ACTIVE THEN RETURN TRUE OTHERWISE RETURN THE FALSE")
	@SecurityRequirement(name= "Bearer Authentication")
	@PreAuthorize("hasAnyRole('Admin')")
	@GetMapping("/active/{name}")
	public List<Student> getActiveTrue(@PathVariable("name") String name) {

		List<Student> students = studentService.getActive(name);

		if (students != null && !students.isEmpty()) {
			System.out.println("Student(s) with name '" + name + "' is/are active.");
		} else {
			System.out.println("No active student(s) found with name: " + name);
		}

		return students;
	}
	
	@Operation(summary = "THIS IS THE COUNT METHOD USING NAME", description = "USING THIS METHOD TO CHECK THE USER AND ADMIN IS DEACTIVE OR NOT IF ACTIVE THEN RETURN TRUE OTHERWISE RETURN THE FALSE")
	@SecurityRequirement(name= "Bearer Authentication")
	@PreAuthorize("hasAnyRole('User')")
	@GetMapping("/deactive/{name}")
	public Student getActiveFalse(@PathVariable("name") String name) {

		Student student = studentService.getActiveFalse(name);

		if (student != null && !student.isActive()) {
			System.out.println("Student with name'" + name + "' is/are not active");
		} else {
			System.out.println("Active student(s) found with name: " + name);
		}

		return student;
	}
}
