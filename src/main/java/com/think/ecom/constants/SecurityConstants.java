package com.think.ecom.constants;

public class SecurityConstants {
	
	private SecurityConstants() {
		
	}
	
	public static final String[] WHITELIST_PATH = { 
		"/auth/**", 
		"/swagger-ui/**", 
		"/v3/api-docs/**", 
		"/swagger-resources/**",
		"/swagger-ui.html",
		"/check-health"
	};

}
