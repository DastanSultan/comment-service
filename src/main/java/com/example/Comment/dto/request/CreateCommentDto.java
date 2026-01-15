package com.example.Comment.dto.request;

import jakarta.validation.constraints.NotBlank;

public class CreateCommentDto{

    @NotBlank(message = "Text can't be empty")
    private String text;


    protected CreateCommentDto(){}

    public CreateCommentDto(String text){
        this.text = text;
    }

    public String getText( ){
        return text;
    }
}
