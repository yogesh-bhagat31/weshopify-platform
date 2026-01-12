
package com.weshopifyapp.features.users.beans;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsersBean implements Serializable {

    private static final long serialVersionUID = -305742854090098690L;

    private int id;

    private String fname;

    private String lname;

    private String email;

    private String userId;

    private String mobile;

    private boolean isEnabled;

    private boolean isLocked;

    private RolesBean userRoles;

    private boolean isSelfReg;

}




