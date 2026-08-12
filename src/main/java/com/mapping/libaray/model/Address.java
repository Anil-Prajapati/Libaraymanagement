package com.mapping.libaray.model;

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
@Table(name="Address")
@Setter
@Getter
@ToString
@NoArgsConstructor
public class Address {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="address_id")
	private int id;
	
	@Column(name="parmanet_address")
	private String parmanetAddress;
	
	@Column(name="current_address")
	private String currentAddress;
	
	@Column(name="street")
	private String street;
	
	@Column(name="city")
	private String city;
	
	@Column(name="pin_code")
	private int pinCode;
	
	@ManyToOne
	@JoinColumn(name="student_id")
	@JsonBackReference
	private Student student;

	public Address(String parmanetAddress, String currentAddress, String street, String city, int pinCode,
			Student student) {
		super();
		this.parmanetAddress = parmanetAddress;
		this.currentAddress = currentAddress;
		this.street = street;
		this.city = city;
		this.pinCode = pinCode;
		this.student = student;
	}
	
	

}
