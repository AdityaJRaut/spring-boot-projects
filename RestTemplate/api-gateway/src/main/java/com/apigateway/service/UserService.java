package com.apigateway.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.apigateway.model.User;
import com.apigateway.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository repository;

	@Autowired
	private PasswordEncoder encoder;

	public User registerUser(User user) {
		user.setPassword(encoder.encode(user.getPassword()));
		return repository.save(user);
	}
	
	

}
