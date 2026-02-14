package com.sample.secure3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sample.secure3.service.RegistrationService;

@RestController
public class RegistrationController {
	
	@Autowired
	RegistrationService registrationService;
	
	@GetMapping("/add")
	public String registerUser(@RequestParam String username, @RequestParam String password) {
		System.out.println("Received request");
		return registrationService.register(username, password);		
	}
	
	@GetMapping("/hello")
	public String sayHello() {
		return "Guten Tag";
	}
}
