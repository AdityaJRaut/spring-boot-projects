package com.springuser.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.springuser.domain.User;
import com.springuser.service.UserService;

@Controller
@RequestMapping("/v1/users")
public class UserController {
	@Autowired
	private UserService userService;
	
	@PostMapping
	public ResponseEntity<User> addUser(@RequestBody User user)
	{
		return new ResponseEntity<>(userService.saveUser(user), HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<User>> getUsers()
	{
		return new ResponseEntity<>(userService.getUsers(),HttpStatus.OK);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<User> updateUser(@PathVariable int id,@RequestBody User user)
	{
		User upUser=userService.getUserById(id);
		upUser.setUsername(user.getUsername());
		upUser.setPassword(user.getPassword());
		return new ResponseEntity<User>(userService.saveUser(upUser),HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteUser(@PathVariable int id)
	{
		userService.deleteUser(id);
		return new ResponseEntity<String>("User deleted successfully...",HttpStatus.OK);
	}
	

}
