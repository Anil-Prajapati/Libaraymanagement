package com.mapping.libaray.jwtController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mapping.libaray.request.JwtRequest;
import com.mapping.libaray.response.JwtResponse;
import com.mapping.libaray.service.JwtService;


@RestController
public class JwtController {
	
	@Autowired
	private JwtService jwtService;
	
	
	@PostMapping("/authentication")
	public JwtResponse createJwtToken(@RequestBody JwtRequest jwtRequest) {
		return jwtService.createJwtLogin(jwtRequest);
	}

}
