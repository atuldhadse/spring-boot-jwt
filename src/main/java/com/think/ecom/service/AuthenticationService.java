package com.think.ecom.service;

import com.think.ecom.dto.LoginResponseDto;
import com.think.ecom.dto.LoginUserDto;
import com.think.ecom.dto.RegisterUserDto;
import com.think.ecom.entity.User;

public interface AuthenticationService {

	public User signup(RegisterUserDto user);

	public LoginResponseDto authenticate(LoginUserDto user);

}
