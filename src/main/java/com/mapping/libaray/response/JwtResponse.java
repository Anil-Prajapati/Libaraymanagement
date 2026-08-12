package com.mapping.libaray.response;

import com.mapping.libaray.model.Student;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponse {
	
	private Student student;
	private String token;
	

}
