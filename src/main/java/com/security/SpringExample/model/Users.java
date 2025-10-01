package com.security.SpringExample.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
@Entity
public class Users {
    @Id
    private int id;
    private String username;
    private String password;

}
