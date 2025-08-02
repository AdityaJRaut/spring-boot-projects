package com.ecommerce.auth.service;

import com.ecommerce.auth.dto.LoginRequestDTO;
import com.ecommerce.auth.dto.LoginResponseDTO;
import com.ecommerce.auth.dto.UserRequestDTO;
import com.ecommerce.auth.dto.UserResponseDTO;

public interface UserService {

	UserResponseDTO registerUser(UserRequestDTO userRequestDTO);
	LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
}
