package com.think.ecom.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.think.ecom.entity.Temp;
import com.think.ecom.repository.TempRepository;

@RestController
public class Check {

	@Autowired
	private TempRepository tempRepo;

	@GetMapping("/hello")
	public String sayHello() {
		return "Hello MPS!!";
	}

	@PostMapping("/checkTemp")
	public String checkTemp(@RequestBody Temp temp) {
		tempRepo.saveAndFlush(temp);
		return "done";
	}

}
