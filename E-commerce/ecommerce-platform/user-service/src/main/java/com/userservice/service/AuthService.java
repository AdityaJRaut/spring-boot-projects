package com.userservice.service;

import com.userservice.dto.AuthResponse;
import com.userservice.dto.LoginRequest;
import com.userservice.dto.RegisterRequest;
import com.userservice.dto.RegisterResponse;

public interface AuthService {
	RegisterResponse register(RegisterRequest request);

	AuthResponse login(LoginRequest request);
}
