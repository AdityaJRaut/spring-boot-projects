package com.user_service.util;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private final String SECRET = "adityaraut123456789adityaraut123456789adityaraut123456789";
	private final long EXPIRATION = 1000 * 60; // 1 minute

	private final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());

	public String generateToken(String username) {
		return Jwts.builder().subject(username).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + EXPIRATION)).signWith(key).compact();

	}

	public String extractUsername(String token) {
		// System.out.println("inside extract username");
		Claims claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
		return claims.getSubject();

	}

	public boolean validateToken(String token) {
		Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
		return true;
	}

}