package com.springuser.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.springuser.exception.CustomAccessDeniedHandler;
import com.springuser.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

	@Autowired
	CustomUserDetailsService userDetailsService;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.PUT, "/v1/users/**").hasAuthority("ADMIN")
				.requestMatchers(HttpMethod.DELETE, "/v1/users/**").hasAuthority("ADMIN")
				.requestMatchers("/v1/users/**").hasAnyAuthority("USER", "ADMIN").anyRequest().permitAll());
		http.csrf(csrf -> csrf.disable());
		http.exceptionHandling(ex -> ex.accessDeniedHandler(new CustomAccessDeniedHandler()));
		return http.build();
	}

	@Bean
	AuthenticationManager authenticationManager(HttpSecurity http, PasswordEncoder encoder) throws Exception {

		AuthenticationManagerBuilder builder = http.getSharedObject(AuthenticationManagerBuilder.class);
		builder.userDetailsService(userDetailsService).passwordEncoder(encoder);
		return builder.build();
	}
}
