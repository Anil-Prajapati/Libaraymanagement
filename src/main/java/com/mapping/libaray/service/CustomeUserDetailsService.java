package com.mapping.libaray.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mapping.libaray.model.Student;
import com.mapping.libaray.repository.StudentRepository;

@Service
@Primary
public class CustomeUserDetailsService implements UserDetailsService{
	
	@Autowired
	private StudentRepository repository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		Student student = repository.findByNameIgnoreCase(username);
		
		CustomUserDetail customUserDetail = null;
		if(student != null) {
			customUserDetail = new CustomUserDetail();
			customUserDetail.setStudent(student);
		}
		return customUserDetail;
	}

}
