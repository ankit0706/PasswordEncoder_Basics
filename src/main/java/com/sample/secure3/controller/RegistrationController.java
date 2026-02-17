package com.sample.secure3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sample.secure3.model.RegisteredUser;
import com.sample.secure3.service.RegistrationService;
import com.sample.secure3.service.UserSearchService;

@RestController
public class RegistrationController {
	
	@Autowired
	RegistrationService registrationService;
	
	@Autowired
	UserSearchService userSearchService;
	
	@GetMapping("/addNewUser")
	public String registerUser(@RequestParam String username, @RequestParam String password) {
		System.out.println("Received request");
		return registrationService.register(username, password);		
	}
	/**
	 * provide user id and password, if correct id will be returned
	 * @param id
	 * @return
	 */
	@GetMapping("/validate")
	public RegisteredUser sayHello(@RequestParam int id, @RequestParam String password) {
		RegisteredUser user =  userSearchService.getUser(id);
		if(user == null || 
				userSearchService.validateUser(password, user.getPassword()) == false) {
			return null;
		}else {
			return user;
		}
	}
}
