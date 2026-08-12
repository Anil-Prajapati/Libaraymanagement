package com.mapping.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapping.model.Order;
import com.mapping.repository.OrderRepository;

@Service
public class OrderService {

	
	@Autowired
	private OrderRepository orderRepository;
	
	public Iterable<Order> getAll(){
		
		return orderRepository.findAll();
	}
	
	public Order create(Order order) {
		return orderRepository.save(order);
	}
}
