package com.weshopifyapp.features.users;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.springframework.beans.factory.annotation.Autowired;


import com.weshopifyapp.features.users.persistence.models.RoleToPermisions;
import com.weshopifyapp.features.users.persistence.models.Roles;
import com.weshopifyapp.features.users.persistence.repository.PermissionsRepository;
import com.weshopifyapp.features.users.persistence.repository.RolesRepository;


@TestMethodOrder(OrderAnnotation.class)
public class RolesTest extends PermissionsTest {

    @Autowired
    private RolesRepository rolesRepo;

    @Autowired
    private PermissionsRepository permissions;


    @Test
    @Order(2)
    public void testCreateRole() {

        Roles role = new Roles();

        RoleToPermisions rolesToPerm = RoleToPermisions.builder()
                .permissions(permissions.findById(1).get())
                .roles(role)
                .build();

        role.setRole_to_permissions(Arrays.asList(rolesToPerm));
        role.setName("Admin");
        rolesRepo.save(role);
        assertNotNull(role.getRole_to_permissions());
        assertNotNull(role.getRoleId());

    }

}
