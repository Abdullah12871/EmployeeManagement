package com.example.demo.security;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	private final String SECRET ="mysecretkeymysecretkeymysecretkey";
	
	public String generateToken(String username, String role) {
		return Jwts.builder()
				.setSubject(username)
				.claim("role", role)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+ 100*60*60))
				.signWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
				.compact();
	}
	
//	Extract Username
	public String extractUsername(String token) {
		return getClaims(token).getSubject();
	}
	
//	Extract role
	public String extractRole(String token) {
		return getClaims(token).get("role", String.class);
	}
	
//	Validate token
	public boolean validateToken(String token) {
		try {
			getClaims(token);
			return true;
		}
		catch(Exception e) {
			return false;
		}
	}
	
	private Claims getClaims(String token) {
		return Jwts.parser()
				.setSigningKey(SECRET.getBytes())
				.build()
				.parseClaimsJws(token)
				.getBody();
	}
}
