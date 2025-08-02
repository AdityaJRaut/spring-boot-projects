package com.user_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user_service.entity.User;
import com.user_service.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository repository;
	public User addUser(User user) {
		
		return repository.save(user);
	}
	public User getUserById(int id) {
		
		return repository.findById(id).orElseThrow(()-> new IllegalArgumentException("User Not found"));
	}


}
