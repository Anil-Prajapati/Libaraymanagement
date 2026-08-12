package com.mapping.libaray.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

import org.springframework.beans.factory.annotation.Autowired;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfiguration {
	
	@Autowired
	private UserDetailsService userDetailsService;	
	
//	@Bean
//	public UserDetailsService userDetailsService() {
//		UserDetails details = User.builder()
//				.username("Anil")
//				.password("{noop}Anil")
//				.roles("Admin")
//				.build();
//		
//		UserDetails detailsUser = User.builder()
//				.username("Rahul")
//				.password("{noop}Rahul")
//				.roles("User")
//				.build();
//		
//		return new InMemoryUserDetailsManager(details,detailsUser);
//	}
	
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
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http.csrf(csrf -> csrf.disable())
                .cors(cors -> cors.disable())
                .authorizeHttpRequests(auth -> auth.requestMatchers("/students/create")
                        .permitAll())
                .authorizeHttpRequests(auths -> auths.anyRequest()
                        .authenticated())
                .httpBasic(withDefaults()).build();		
	}
}
