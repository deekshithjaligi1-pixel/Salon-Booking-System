package com.SaloonBookingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SaloonBookingSystem.model.User;

public interface UserRepository extends JpaRepository<User,Long>{
	
}


