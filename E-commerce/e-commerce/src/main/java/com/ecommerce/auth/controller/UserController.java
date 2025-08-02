package com.ecommerce.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.auth.dto.LoginRequestDTO;
import com.ecommerce.auth.dto.LoginResponseDTO;
import com.ecommerce.auth.dto.UserRequestDTO;
import com.ecommerce.auth.dto.UserResponseDTO;
import com.ecommerce.auth.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class UserController {

	@Autowired
	UserService service;

	@PostMapping("/register")
	public ResponseEntity<UserResponseDTO> register(@RequestBody UserRequestDTO request) {
		UserResponseDTO response = service.registerUser(request);
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request){
		LoginResponseDTO response=service.login(request);
		return ResponseEntity.ok(response);
	}

}
