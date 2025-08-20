package com.think.ecom.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class LoginResponseDto {

	private String username;

	private String jwtToken;

	private Long expiresIn;

}
