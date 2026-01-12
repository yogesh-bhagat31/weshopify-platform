package com.weshopifyapp.features.users.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.weshopifyapp.features.users.persistence.models.Permissions;

public interface PermissionsRepository extends JpaRepository<Permissions, Integer> {
	
	

}
