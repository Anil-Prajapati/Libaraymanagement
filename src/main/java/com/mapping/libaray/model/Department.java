package com.mapping.libaray.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="department")
@Setter
@Getter
@ToString
@NoArgsConstructor
public class Department {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="department_id")
	private int id;
	
	@Column(name="department_name")
	private String departmentName;
	
	@OneToOne
	@JoinColumn(name="student_id")
	@JsonBackReference
	private Student student;

	public Department(String departmentName, Student student) {
		super();
		this.departmentName = departmentName;
		this.student = student;
	}
	

}
