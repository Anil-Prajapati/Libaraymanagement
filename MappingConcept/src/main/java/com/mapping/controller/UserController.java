package com.mapping.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mapping.model.User;
import com.mapping.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/all")
	public Iterable<User> getAll(){
		return userService.getAll();
	}
	
	
	@PostMapping("/create")
	public User create(@RequestBody User user) {
		return userService.create(user);
	}

}
