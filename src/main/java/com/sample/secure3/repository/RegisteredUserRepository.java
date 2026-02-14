package com.sample.secure3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sample.secure3.model.RegisteredUser;

public interface RegisteredUserRepository extends JpaRepository<RegisteredUser, Long>{

}
