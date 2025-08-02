package com.user_service.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.user_service.dto.LoginRequestDto;
import com.user_service.dto.LoginResponseDto;
import com.user_service.dto.UserRequestDto;
import com.user_service.dto.UserResponseDto;
import com.user_service.entity.User;
import com.user_service.exception.InvalidPasswordException;
import com.user_service.exception.UserNameNotFoundException;
import com.user_service.repository.UserRepository;
import com.user_service.service.UserService;
import com.user_service.util.JwtUtil;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository repository;

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private PasswordEncoder encoder;

	@Override
	public UserResponseDto register(UserRequestDto request) {

		User user = new User();
		user.setName(request.getName());
		user.setUsername(request.getUsername());
		user.setPassword(encoder.encode(request.getPassword()));
		User savedUser = repository.save(user);
		UserResponseDto response = new UserResponseDto();
		response.setId(savedUser.getId());
		response.setName(savedUser.getName());
		response.setUsername(savedUser.getUsername());
		return response;
	}

	@Override
	public LoginResponseDto generateToken(LoginRequestDto request) {

		User user = repository.findByUsername(request.getUsername())
				.orElseThrow(() -> new UserNameNotFoundException("Username not found"));

		if (!encoder.matches(request.getPassword(), user.getPassword())) {
			throw new InvalidPasswordException("Invalid password");
		}

		String token = jwtUtil.generateToken(user.getUsername());
		return new LoginResponseDto(token);
	}

}
