package com.mapping.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Table(name="department_table")
@Setter
@Getter
@NoArgsConstructor
@ToString
public class Department {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name= "department_id")
	private int id;
	
	@Column(name= "department_name")
	private String departmentName;
	
	@Column(name= "branch_name")
	private String barnchName;
	
	@Column(name= "roll_no")
	private int rollNo;
	
	@ManyToOne
	@JoinColumn(name="student_id")
	@JsonBackReference
	private Student student;

	public Department(String departmentName, String barnchName, int rollNo, Student student) {
		super();
		this.departmentName = departmentName;
		this.barnchName = barnchName;
		this.rollNo = rollNo;
		this.student = student;
	}

}
