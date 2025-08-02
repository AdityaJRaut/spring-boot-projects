package com.user_service.service;

import com.user_service.dto.LoginRequestDto;
import com.user_service.dto.LoginResponseDto;
import com.user_service.dto.UserRequestDto;
import com.user_service.dto.UserResponseDto;

public interface UserService {

	UserResponseDto register(UserRequestDto user);
	LoginResponseDto generateToken(LoginRequestDto request);
}
