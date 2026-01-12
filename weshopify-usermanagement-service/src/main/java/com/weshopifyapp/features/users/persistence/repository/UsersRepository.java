package com.weshopifyapp.features.users.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.weshopifyapp.features.users.persistence.models.Users;

public interface UsersRepository extends JpaRepository<Users, Integer> {
	
	

}
