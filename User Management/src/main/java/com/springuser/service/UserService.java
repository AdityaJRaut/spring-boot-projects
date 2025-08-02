package com.springuser.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.springuser.domain.User;
import com.springuser.exception.UserNotFoundException;
import com.springuser.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired(required = false)
    PasswordEncoder passwordEncoder;
    
    public User saveUser(User user)
    { 	
    	user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public List<User> getUsers()
    {
        return userRepository.findAll();
    }
    
    public User getUserById(int id)
    {
    	return userRepository.findById(id).orElseThrow(()->new UserNotFoundException("No user found with id :"+id ));
    }
    
    public void deleteUser(int id)
    {
    	userRepository.deleteById(id);
    }
}
