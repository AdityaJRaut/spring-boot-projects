package com.ecommerce.auth.util;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import com.ecommerce.auth.entity.User;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private final String SECRET = "mysecretkey123456789mysecretkeymysecretkey123456789mysecretkey";
	private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
	private final long EXPIRATION = 1000 * 60 * 60 * 10;

	public String generateToken(User user) {
		return Jwts.builder().setSubject(user.getUsername()).claim("role", user.getRole().name())
				.setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis() + EXPIRATION)).signWith(key)
				.compact();
	}

	public String extractUserName(String token) {
		return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getSubject();
	}

	public String extractClaim(String token) {
		if (token == null || token.trim().isEmpty()) {
			throw new IllegalArgumentException("JWT token is null or empty");
		}

		return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().get("role",
				String.class);
	}

	public boolean validateToken(String token) {
		try {
			Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
			return true;
		} catch (JwtException e) {
			return false;
		}
	}
}
