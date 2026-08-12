package com.mapping.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapping.model.Student;
import com.mapping.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	public Iterable<Student> getAll(){
		
		return studentRepository.findAll();
	}
	
	public Student create(Student user) {
		return studentRepository.save(user);
	}

}
