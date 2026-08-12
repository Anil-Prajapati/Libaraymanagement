package com.mapping.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mapping.model.Employee;

import jakarta.transaction.Transactional;


@Repository
@Transactional
public interface EmployeeRepository extends CrudRepository<Employee, Integer> {

}
