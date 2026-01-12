package com.weshopifyapp.features.categories.model;

import java.io.Serializable;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Categories implements Serializable {

    private static final long serialVersionUID = -605593816332602131L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String alias;
    private int parentCategory;
    private String image;
    private boolean isEnabled;
    @Temporal(value = TemporalType.TIMESTAMP)
    private Date createdDate;
    @Temporal(value = TemporalType.TIMESTAMP)
    private Date modifiedDate;

}
