package com.mapping.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mapping.model.Order;
import com.mapping.service.OrderService;

@RestController
public class OrderController {

	
	@Autowired
	private OrderService OrderService;
	
	@GetMapping("/order/all")
	public Iterable<Order> getAll(){
		return OrderService.getAll();
	}
	
	
	@PostMapping("/order/create")
	public Order create(@RequestBody Order order) {
		return OrderService.create(order);
	}
}
