package com.userservice.dto;

import com.userservice.entity.Role;

import lombok.Data;
@Data
public class RegisterResponse {
	private Long id;
	private String username;
	private String email;
	private Role role;
}
