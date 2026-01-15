package com.example.Comment.dto.request;

import jakarta.validation.constraints.NotBlank;

public class CreateTaskDto{
    @NotBlank(message = "Name can't be empty")
    private final String name;

    @NotBlank(message = "Description can't be empty")
    private final String description;

    public CreateTaskDto(String name, String description){
        this.name = name;
        this.description = description;
    }

    public String getName( ){
        return name;
    }

    public String getDescription( ){
        return description;
    }
}
