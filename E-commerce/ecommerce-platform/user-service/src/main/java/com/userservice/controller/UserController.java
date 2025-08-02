package com.userservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.userservice.entity.User;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@GetMapping("/me")
	public ResponseEntity<String> getCurrentUserName() {
	    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	    return ResponseEntity.ok("Hello, " + ((User)auth.getPrincipal()).getUsername());
	}
}
