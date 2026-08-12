package com.mapping.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "user_mapping_table")
@Setter
@Getter
@ToString
@NoArgsConstructor
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_id")
	private int id;

	@Column(name = "user_name")
	private String userName;

	@Column(name = "user_email")
	private String email;

	@Column(name = "user_password")
	private String password;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinTable(name = "user_profile", 
	joinColumns = {
			@JoinColumn(name = "user_id", referencedColumnName = "user_id") },
	inverseJoinColumns = {
					@JoinColumn(name = "profile_id", referencedColumnName = "profile_id") })
	@JsonManagedReference
	private Profile profile;

	public User(String userName, String email, String password, Profile profile) {
		super();
		this.userName = userName;
		this.email = email;
		this.password = password;
		this.profile = profile;
	}

}
