package com.mapping.libaray.util;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {

	private static final String SECREATE_KEY = "anil_prajapati";
	private static final int VALIDE_TOKEN = 60;

	public String getUserNameFromToken(String token) {
		return getClaimsFromToken(token, Claims::getSubject);
	}

	public <T> T getClaimsFromToken(String token, Function<Claims, T> claimsresolver) {
		Claims claims = getAllClaimsFromToken(token);
		return claimsresolver.apply(claims);
	}

	public Claims getAllClaimsFromToken(String token) {

		return Jwts.parser().setSigningKey(SECREATE_KEY).parseClaimsJws(token).getBody();
	}

	public boolean validToken(String token, UserDetails userDetails) {
		String userName = getUserNameFromToken(token);
		return (userName.equals(userDetails.getUsername()) && !isExpirationDate(token));

	}

	private boolean isExpirationDate(String token) {
		// TODO Auto-generated method stub
		final Date expirationDateFromToken = expirationDateFromToken(token);
		return expirationDateFromToken.before(new Date());
	}

	private Date expirationDateFromToken(String token) {
		// TODO Auto-generated method stub
		return getClaimsFromToken(token, Claims::getExpiration);
	}

	public String generateToken(UserDetails userDetails) {
		Map<String, Object> claims = new HashMap<String, Object>();
		return Jwts.builder().setClaims(claims).setSubject(userDetails.getUsername())
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + VALIDE_TOKEN + 100000))
				.signWith(SignatureAlgorithm.HS512, SECREATE_KEY).compact();

	}

}
