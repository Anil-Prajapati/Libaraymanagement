package com.mapping.libaray.model;

import java.io.Serializable;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
@Table(name="role")
@Setter
@Getter
@ToString
@NoArgsConstructor
public class Roles implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name= "role_id")
	private int id;
	
	@Column(name= "role_name")
	private String roleName;
	
	@Column(name= "role_description")
	private String description;
	
	
	@ManyToMany(mappedBy = "roles")
	@JsonIgnore
	private Set<Student> student;
	
	

}
