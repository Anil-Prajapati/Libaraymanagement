package com.mapping;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.mapping.model.Profile;
import com.mapping.model.User;
import com.mapping.service.UserService;

@SpringBootApplication
public class MappingConceptApplication implements CommandLineRunner{

	@Autowired
	private UserService userService;
	
	public static void main(String[] args) {
		SpringApplication.run(MappingConceptApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		User user = new User();
		user.setUserName("Anil");
		user.setEmail("aprajapati8081@gmail.com");
		user.setPassword("12345");
		
		
		Profile profile = new Profile();
		profile.setBio("Software Engineer");
		profile.setBioSummary("i am a software engineer");
		
		user.setProfile(profile);
		profile.setUser(user);
		
		userService.create(user);
		
	}

}
