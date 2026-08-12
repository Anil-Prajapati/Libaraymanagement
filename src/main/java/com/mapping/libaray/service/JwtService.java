package com.mapping.libaray.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mapping.libaray.model.Student;
import com.mapping.libaray.repository.StudentRepository;
import com.mapping.libaray.request.JwtRequest;
import com.mapping.libaray.response.JwtResponse;
import com.mapping.libaray.util.JwtUtil;

@Service
public class JwtService implements UserDetailsService {

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	@Lazy
	private AuthenticationManager authenticationManager;

	public JwtResponse createJwtLogin(JwtRequest jwtRequest) {
		String studentName = jwtRequest.getName();
		String studentPassword = jwtRequest.getPassword();

		if (studentName == null || studentName.isEmpty()) {
			throw new RuntimeException("Student name is required");
		}

		Student student = findByStudentNameOrEmailOrContactIgnoreCase(studentName, 0);
		if (student == null || !authentication(studentName, studentPassword)) {
			throw new RuntimeException("Invalid login credentials");
		}

		final UserDetails userDetails = loadUserByUsername(studentName);
		String generateToken = jwtUtil.generateToken(userDetails);

		return new JwtResponse(student, generateToken); // Ensure student is passed correctly
	}

	public Set<SimpleGrantedAuthority> simpleGrantedAuthorities(Student student) {
		Set<SimpleGrantedAuthority> authorities = new HashSet<>();
		student.getRoles().forEach(role -> {
			authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRoleName()));
		});
		return authorities;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Student student = studentRepository.findByNameIgnoreCase(username);
		if (student != null) {
			return new User(student.getName(), student.getPassword(), simpleGrantedAuthorities(student));
		} else {
			throw new UsernameNotFoundException("Student name is required...");
		}
	}

	public Student findByStudentNameOrEmailOrContactIgnoreCase(String studentNameOrEmailOrContact, long contact) {
		Student student = studentRepository.findByNameIgnoreCase(studentNameOrEmailOrContact);
		if (student == null) {
			student = studentRepository.findByEmailIgnoreCase(studentNameOrEmailOrContact);
		}
		if (student == null) {
			student = studentRepository.findByContact(contact);
		}
		return student;
	}

	public boolean authentication(String name, String password) {
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(name, password));
			return true;
		} catch (BadCredentialsException e) {
			System.out.println("Bad credentials, please enter the correct student name");
			return false;
		} catch (DisabledException e) {
			System.out.println("Student account is disabled");
			return false;
		}

	}
}
