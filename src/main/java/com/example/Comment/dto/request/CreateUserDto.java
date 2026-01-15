package com.example.Comment.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;

public class CreateUserDto{
    private final String name;
    @Column(unique = true)
    @Email
    private final String email;
    private final String password;
    private final String roleName;

    public CreateUserDto(String name, String email, String password, String roleName){
        this.name = name;
        this.email = email;
        this.password = password;
        this.roleName = roleName;
    }

    public String getName( ){
        return name;
    }

    public String getEmail( ){
        return email;
    }

    public String getPassword( ){
        return password;
    }

    public String getRoleName( ){
        return roleName;
    }
}
