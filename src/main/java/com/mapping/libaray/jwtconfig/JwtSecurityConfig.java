package com.mapping.libaray.jwtconfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
@EnableWebSecurity
public class JwtSecurityConfig {

	@Autowired
	@Lazy
	private UserDetailsService userDetailsService;
	
	@Autowired
	@Lazy
	private AuthenticationEntryPoint authenticationEntryPoint;
	
	@Autowired
	@Lazy
	private RequestFilter requestFilter;

	@Bean
	DaoAuthenticationProvider daoAuthenticationProvider() {
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
		daoAuthenticationProvider.setUserDetailsService(userDetailsService);
		daoAuthenticationProvider.setPasswordEncoder(encryptPassword());

		return daoAuthenticationProvider;
	}

	@Bean
	BCryptPasswordEncoder encryptPassword() {
		// TODO Auto-generated method stub
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	AuthenticationManager authenticationManager(HttpSecurity http)throws Exception {
		return http.getSharedObject(AuthenticationManagerBuilder.class).build();
	}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
	   http.csrf(csrf-> csrf.disable())
				.authorizeHttpRequests(authorize-> 
				                       authorize.requestMatchers(
				                    		   "/authentication",
				                    		   "/students/create",
				                    		   "/students/all",
				                    		   "/swagger-resources/**",
							                    "/swagger-ui.html",
							                    "/swagger-ui/**",
							                    "/v3/api-docs/**",
							                    "/v2/api-docs/**",
							                    "/webjars/**",
							                    "/actuator/**" )
				                       .permitAll()
						).authorizeHttpRequests(authorize-> authorize.anyRequest().authenticated())
				.exceptionHandling(handling-> handling.authenticationEntryPoint(authenticationEntryPoint))
				.sessionManagement(management-> management.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
				
				http.addFilterBefore(requestFilter, UsernamePasswordAuthenticationFilter.class);
				
				return http.build();
				
				
	}

}
