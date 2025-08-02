package com.user_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	@GetMapping
	public ResponseEntity<String> getProducts(HttpServletRequest request)
	{
		System.out.println(request.getAttribute("expired"));
		if(request.getAttribute("expired")!=null)
		{
			return new ResponseEntity<String>("Token Expired...",HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<String>("Product list is secured and token-verified!",HttpStatus.OK);
	}
}
