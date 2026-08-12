package com.mapping.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "employee_table")
@Setter
@Getter
@ToString
@NoArgsConstructor
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "emp_id")
	private int id;
	
	@Column(name = "emp_name")
	private String empName;
	
	@Column(name = "emp_code")
	private String empCode;
	
	@ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinTable(name = "employee_leptop",
	joinColumns = {
			@JoinColumn(name = "emp_id", referencedColumnName = "emp_id") }, 
	inverseJoinColumns = {
		    @JoinColumn(name = "lp_id", referencedColumnName = "lp_id") }

	)
	
	
	private List<Leptop> leptops;

	public Employee(String empName, String empCode, List<Leptop> leptops) {
		super();
		this.empName = empName;
		this.empCode = empCode;
		this.leptops = leptops;
	}

	
}
