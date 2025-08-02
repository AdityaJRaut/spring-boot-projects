package com.url_management.dtos;

public class AuthResponse {

	private String token;

	public AuthResponse(String token) {
		super();
		this.token = token;
	}

	public String getToken() {
		return token;
	}
	
	
}
