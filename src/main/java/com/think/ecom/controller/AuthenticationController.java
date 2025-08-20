package com.think.ecom.controller;

import java.net.URI;
import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.think.ecom.dto.LoginUserDto;
import com.think.ecom.dto.RegisterUserDto;
import com.think.ecom.entity.User;
import com.think.ecom.response.ResponseDto;
import com.think.ecom.service.AuthenticationService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthenticationController {

	@Autowired
	private AuthenticationService authService;

	@PostMapping("/v1/signup")
	public ResponseEntity<ResponseDto<User>> signUp(@RequestBody RegisterUserDto user) {
		log.info("Creating user with username: {}", user.getUsername());
        User usr = authService.signup(user);
        ResponseDto<User> response = ResponseDto.success(usr, "User created successfully");
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(usr.getId())
                .toUri();
        return ResponseEntity.created(location).body(response);
	}

	@PostMapping("/v1/authenticate")
	public ResponseEntity<?> authenticate(@RequestBody LoginUserDto user) {
		return ResponseEntity.ok(authService.authenticate(user));
	}

}
