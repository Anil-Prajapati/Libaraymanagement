package com.mapping.libaray.repository;

import java.util.List;

//import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mapping.libaray.model.Student;

//import jakarta.persistence.LockModeType;
import jakarta.transaction.Transactional;


@Repository
@Transactional
public interface StudentRepository extends CrudRepository<Student, Integer> {
	
//	@Lock(LockModeType.PESSIMISTIC_WRITE)
//	public List<Student> findByName(String name);
	
	public Student findByNameIgnoreCase(String name);
	
	public List<Student> findByEmailAndName(String email, String name);
	
	boolean existsByName(String name);
	
	boolean existsById(int id);
	
	double countByName(String Name);
	
	List<Student> findByNameAndActiveTrue(String name);
	
	public Student findByNameAndActiveFalse(String name);
	
	public Student findByEmailIgnoreCase(String email);
	
	public Student findByContact(long contact);
	
	public Student findByNameOrEmailOrContact(String name, String email, long contact);

}
