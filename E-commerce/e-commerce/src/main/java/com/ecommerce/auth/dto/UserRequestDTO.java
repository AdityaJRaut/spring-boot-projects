package com.ecommerce.auth.dto;

import com.ecommerce.auth.entity.Role;

import lombok.Data;

@Data
public class UserRequestDTO {

	private String fullName;
	private String username;
	private String password;
	private String email;
	private Role role;
}
