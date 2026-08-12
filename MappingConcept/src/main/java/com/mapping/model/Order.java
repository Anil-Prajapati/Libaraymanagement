package com.mapping.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "order_table")
@Setter
@Getter
@ToString
@NoArgsConstructor
public class Order {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private int id;
	
	@Column(name="order_id")
	private int orderId;
	
	@Column(name="order_name")
	private String orderName;
	
	@Column(name="order_type")
	private String orderType;
	
	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JsonManagedReference
	private List<Customer> customer;

	public Order(int orderId, String orderName, String orderType, List<Customer> customer) {
		super();
		this.orderId = orderId;
		this.orderName = orderName;
		this.orderType = orderType;
		this.customer = customer;
	}
	
}
