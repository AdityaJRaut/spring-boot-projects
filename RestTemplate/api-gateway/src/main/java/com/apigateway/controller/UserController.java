package com.apigateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apigateway.model.User;
import com.apigateway.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class UserController {

	private UserService service;

	public UserController(UserService service) {
		this.service = service;
	}

	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@PostMapping("/login")
	public ResponseEntity<String> generateToken() {
		return new ResponseEntity<String>("logged in successfully", HttpStatus.ACCEPTED);
	}

	//@PreAuthorize("hasRole('ROLE_ADMIN')")
	@PostMapping("/register")
	public ResponseEntity<User> registerUser(@RequestBody User user) {
		return new ResponseEntity<User>(service.registerUser(user), HttpStatus.CREATED);
	}

}
