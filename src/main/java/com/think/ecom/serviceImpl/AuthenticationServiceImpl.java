package com.think.ecom.serviceImpl;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.think.ecom.dto.LoginResponseDto;
import com.think.ecom.dto.LoginUserDto;
import com.think.ecom.dto.RegisterUserDto;
import com.think.ecom.entity.User;
import com.think.ecom.jwt.JwtUtils;
import com.think.ecom.repository.UserRepository;
import com.think.ecom.service.AuthenticationService;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;

	private final AuthenticationManager authenticationManager;

	private final JwtUtils jwtUtils;

	private final ObjectMapper objectMapper;

	public AuthenticationServiceImpl(UserRepository userRepository, AuthenticationManager authenticationManager,
			PasswordEncoder passwordEncoder, JwtUtils jwtUtils, ObjectMapper objectMapper) {
		this.authenticationManager = authenticationManager;
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtils = jwtUtils;
		this.objectMapper = objectMapper;
	}

	@Override
	public User signup(RegisterUserDto user) {
		User newUser = objectMapper.convertValue(user, User.class);
		newUser.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(newUser);
	}

	@Override
	public LoginResponseDto authenticate(LoginUserDto user) {
		authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
		User usr = userRepository.findByUsername(user.getUsername()).orElseThrow();
		return LoginResponseDto.builder().username(usr.getUsername())
				.jwtToken(jwtUtils.generateTokenFromUsername(usr))
				.build();
	}
}
