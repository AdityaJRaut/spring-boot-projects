package com.url_management.loaders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.url_management.entity.User;
import com.url_management.repository.UserRepository;

@Component
public class DataLoader implements CommandLineRunner {

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Override
	public void run(String... args) throws Exception {
		if(userRepository.findByUsername("admin")==null)
		{
			User adminUser=new User(0, "admin", passwordEncoder.encode("admin123"), "ADMIN");
			userRepository.save(adminUser);
		}
		
	}

}
