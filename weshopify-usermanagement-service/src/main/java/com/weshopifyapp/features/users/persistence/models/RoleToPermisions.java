package com.weshopifyapp.features.users.persistence.models;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoleToPermisions implements Serializable {

    private static final long serialVersionUID = 8658109771083486086L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne // ManyRoleToPermissons belongs to one Role
    private Roles roles;//Bahut saari RoleToPermissions(Different records having unique PK) rows same role_id ko refer kar sakti hain

    @ManyToOne //Many RoleToPermissions(Different records having unique PK) belongs to one Permission.
    private Permissions permissions;

}

