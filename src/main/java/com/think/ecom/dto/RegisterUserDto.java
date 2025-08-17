package com.think.ecom.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterUserDto {

	private Long id;

	private String firstName;

	private String lastName;

	private String username;

	private String email;

	private String password;

}