package com.mapping.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapping.model.User;
import com.mapping.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public Iterable<User> getAll(){
		
		return userRepository.findAll();
	}
	
	public User create(User user) {
		return userRepository.save(user);
	}

}
