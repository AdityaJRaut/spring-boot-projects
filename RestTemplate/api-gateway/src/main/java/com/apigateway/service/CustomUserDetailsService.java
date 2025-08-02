package com.apigateway.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.apigateway.model.User;
import com.apigateway.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	private UserRepository repository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = repository.findByUsername(username);
		GrantedAuthority authority=new SimpleGrantedAuthority(user.getRole());
		UserDetails userDetails=new org.springframework.security.core.userdetails.User(username,user.getPassword(),Collections.singleton(authority));
		System.out.println(userDetails);
		return userDetails;
	}

	
}
