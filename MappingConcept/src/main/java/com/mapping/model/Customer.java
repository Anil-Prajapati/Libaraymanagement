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
@Table(name = "customer_table")
@Setter
@Getter
@ToString
@NoArgsConstructor
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "customer_id")
	private int id;

	@Column(name = "customer_name")
	private String customerName;

	@Column(name = "customer_address")
	private String address;

	@ManyToOne
	@JoinColumn(name = "id")
	@JsonBackReference
	private Order order;

	public Customer(String customerName, String address, Order order) {
		super();
		this.customerName = customerName;
		this.address = address;
		this.order = order;
	}

}
