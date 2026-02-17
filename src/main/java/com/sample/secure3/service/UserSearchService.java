package com.sample.secure3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sample.secure3.model.RegisteredUser;
import com.sample.secure3.repository.RegisteredUserRepository;

@Service
public class UserSearchService {
	
	@Autowired
	RegisteredUserRepository registeredUserRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	public RegisteredUser getUser(int id) {
		return registeredUserRepository.findById((long) id).orElse(new RegisteredUser());
	}
	/**
	 * matches method compares the plain text value with encoded value, behind the scene
	 * there is no way to print or read the plain text value back from encoded value
	 * @param rawPassword
	 * @param encodedPassword
	 * @return
	 */
	public boolean validateUser(String rawPassword, String encodedPassword) {
		return passwordEncoder.matches(rawPassword, encodedPassword);
	}
}
