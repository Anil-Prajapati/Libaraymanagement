package com.mapping.libaray.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.mapping.libaray.exception.DataIsNotFound;
import com.mapping.libaray.exception.DuplicateNameIsNotAllow;
import com.mapping.libaray.model.Student;
import com.mapping.libaray.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	public Iterable<Student> getAll() {
		return studentRepository.findAll();
	}

	public Student getStudent(int id) {
	      Student student =  studentRepository.findById(id).orElse(new Student());
	      
	      if(studentRepository.existsById(id)) {
	    	  return student;
	      }else {
	    	  throw new DataIsNotFound("THIS ID -"+student.getId()+"- IS NOT FOUND PLEASE ENTER THE CORRECT ID TO GET THE INFORMATION");
	      }
	}

	public Student create(Student student) {
		
		String password = student.getPassword();
		String encryptPassword = bCryptPasswordEncoder.encode(password);
		student.setPassword(encryptPassword);
		
		student.setStudentId(studentIdInformation());
		Student Students = null;

		if (studentRepository.existsByName(student.getName())) {
			throw new DuplicateNameIsNotAllow("DIPLICATE NAME IS NOT ALLOW = "+student.getName());
		} else {
			student = studentRepository.save(student);
		}
		return Students;
	}

	public Student update(int id, String email, long contact) {

		Student student = studentRepository.findById(id).orElse(new Student());
		student.setEmail(email);
		student.setContact(contact);

		return student;
	}

	public void delete(int id) {
		studentRepository.deleteById(id);
	}

	public Student findByName(String name) {
		return studentRepository.findByNameIgnoreCase(name);
	}

	public List<Student> getEmailStudent(String email, String name) {

		return studentRepository.findByEmailAndName(email, name);
	}

	public double countByStudentName(String name) {

		return studentRepository.countByName(name);
	}

	public List<Student> getActive(String name) {

		return studentRepository.findByNameAndActiveTrue(name);
	}

	public Student getActiveFalse(String name) {

		return studentRepository.findByNameAndActiveFalse(name);
	}
	
	public String studentIdInformation() {
		
		String name = "TCI";
		String lastName = "EXPRESS";
		LocalDateTime time = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy:MM:dd:HH:mm:ss");
		String dates = time.format(formatter);
		
		Random random = new Random();
		int number = 100000+random.nextInt(900000);
		
		return name+dates+lastName+number;
			
	}
}
