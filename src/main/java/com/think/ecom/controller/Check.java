package com.think.ecom.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Check {

	@GetMapping("/check-health")
	public String sayHello() {
		return "Hello MPS!!";
	}

}
