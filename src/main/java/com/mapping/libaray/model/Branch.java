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
@Table(name="branch")
@Setter
@Getter
@ToString
@NoArgsConstructor
public class Branch {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="branch_id")
	private int id;
	
	@Column(name="branch_name")
	private String branchName;
	
	@Column(name="branch_semester")
	private int semester;
	
	@Column(name="branch_hodName")
	private String hodName;
	
	@OneToOne
	@JoinColumn(name="student_id")
	@JsonBackReference
	private Student student;

	public Branch(String branchName, int semester, String hodName, Student student) {
		super();
		this.branchName = branchName;
		this.semester = semester;
		this.hodName = hodName;
		this.student = student;
	}
	
}
