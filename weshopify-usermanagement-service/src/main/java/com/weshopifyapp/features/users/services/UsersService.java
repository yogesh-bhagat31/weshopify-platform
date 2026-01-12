package com.weshopifyapp.features.users.services;

import java.util.List;

import com.weshopifyapp.features.users.beans.UsersBean;
import com.weshopifyapp.features.users.exceptions.RolesNotFoundException;
import com.weshopifyapp.features.users.exceptions.UsersNotFoundException;
import com.weshopifyapp.features.users.persistence.models.Users;

public interface UsersService {

    UsersBean createUser(UsersBean usersBean) throws RolesNotFoundException;

    UsersBean updateUser(UsersBean usersBean);

    UsersBean findUserById(int id) throws UsersNotFoundException;

    UsersBean findUserByEmail(String email);

    List<UsersBean> findAllUsers();

    List<UsersBean> findAllUsers(int currPage, int noOfRecPerPage);

    List<UsersBean> deleteUser(UsersBean usersBean) throws UsersNotFoundException;

    List<UsersBean> deleteUserById(int id) throws UsersNotFoundException;


    List<UsersBean> searchUsers();

    /**
     * Assigning the role to a user is called as provisioning
     * @throws RolesNotFoundException
     */
    Users provisioning(UsersBean user);

    /**
     * Un assign the role to a user is called as de-provisioning
     */
    Users deProvisioning(Users user);

    /**
     * By Default Every Created User will be in the disabled and locked state
     * we have to enable the user and unlock the user
     * @throws UsersNotFoundException
     */
    UsersBean enableUser(int id) throws UsersNotFoundException;


    UsersBean unlockUser(int id) throws UsersNotFoundException;

    UsersBean provisioningRoleToUser(int userId);


}
