package com.mapping.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Table(name = "leptop_table")
@Setter
@Getter
@ToString
@NoArgsConstructor
public class Leptop {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "lp_id")
	private int id;
	
	@Column(name = "lp_name")
	private String leptopName;
	
	@Column(name = "lp_model")
	private String leptopModel;
	
	@Column(name = "lp_version")
	private String leptopVersion;
	
	@ManyToMany(mappedBy = "leptops")
	private List<Employee> employees;

	public Leptop(String leptopName, String leptopModel, String leptopVersion, List<Employee> employees) {
		super();
		this.leptopName = leptopName;
		this.leptopModel = leptopModel;
		this.leptopVersion = leptopVersion;
		this.employees = employees;
	}
	
	
}
