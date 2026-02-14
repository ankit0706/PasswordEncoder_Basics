package com.sample.secure3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sample.secure3.model.RegisteredUser;
import com.sample.secure3.repository.RegisteredUserRepository;

@Service
public class RegistrationService {
	
	@Autowired
	RegisteredUserRepository registeredUserRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	public String register(String username, String password) {
		RegisteredUser regUser = new RegisteredUser();
		regUser.setUsername(username);
		regUser.setPassword(passwordEncoder.encode(password));
		try{
			regUser = registeredUserRepository.save(regUser);
			return "New user registered with id: " + regUser.getId();
		} catch(IllegalArgumentException | OptimisticLockingFailureException ex) {
			System.out.println(ex.getStackTrace().toString());
			return "Failed to register new user";
		}
	}

}
