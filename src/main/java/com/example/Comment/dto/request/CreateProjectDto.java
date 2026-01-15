package com.example.Comment.dto.request;

import jakarta.validation.constraints.NotBlank;

public class CreateProjectDto{
    @NotBlank(message = "Name can't be empty")
    private String name;

    protected CreateProjectDto(){}
    public CreateProjectDto(String name){
        this.name = name;
    }

    public String getName( ){
        return name;
    }
}
