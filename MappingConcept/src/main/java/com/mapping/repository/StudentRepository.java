package com.mapping.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mapping.model.Student;

import jakarta.transaction.Transactional;

@Repository
@Transactional
public interface StudentRepository extends CrudRepository<Student, Integer>{

}
