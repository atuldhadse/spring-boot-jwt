package com.think.ecom.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.think.ecom.dto.LoginUserDto;
import com.think.ecom.dto.RegisterUserDto;
import com.think.ecom.service.AuthenticationService;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

	@Autowired
	private AuthenticationService authService;

	@PostMapping("/v1/signup")
	public ResponseEntity<?> signUp(@RequestBody RegisterUserDto user) {
		return ResponseEntity.ok(authService.signup(user));
	}

	@PostMapping("/v1/authenticate")
	public ResponseEntity<?> authenticate(@RequestBody LoginUserDto user) {
		return ResponseEntity.ok(authService.authenticate(user));
	}

}
