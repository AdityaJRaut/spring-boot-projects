package com.ecommerce.auth.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.auth.dto.LoginRequestDTO;
import com.ecommerce.auth.dto.LoginResponseDTO;
import com.ecommerce.auth.dto.UserRequestDTO;
import com.ecommerce.auth.dto.UserResponseDTO;
import com.ecommerce.auth.entity.User;
import com.ecommerce.auth.repository.UserRepository;
import com.ecommerce.auth.service.UserService;
import com.ecommerce.auth.util.JwtUtil;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;

	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	JwtUtil jwtUtil;

	@Override
	public UserResponseDTO registerUser(UserRequestDTO request) {
		User user = new User();
		user.setUsername(request.getUsername());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setFullName(request.getFullName());
		user.setEmail(request.getEmail());
		user.setRole(request.getRole());
		userRepository.save(user);

		UserResponseDTO response = new UserResponseDTO();
		response.setId(user.getId());
		response.setUsername(user.getUsername());
		response.setEmail(user.getEmail());
		response.setRole(user.getRole().name());
		return response;
	}

	@Override
	public LoginResponseDTO login(LoginRequestDTO request) {
		User user= userRepository.findByUsername(request.getUsername()).orElseThrow(()->new IllegalArgumentException("Username not found"));
		if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new IllegalArgumentException("Invalid Username or Password");
		}
		String token= jwtUtil.generateToken(user);
		return new LoginResponseDTO(token);
	}
}
