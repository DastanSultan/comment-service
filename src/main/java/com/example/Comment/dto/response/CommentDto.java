package com.example.Comment.dto.response;
import java.time.LocalDate;

public class CommentDto{
    private String text;
    private LocalDate localDate;

    public CommentDto(String text, LocalDate localDate){
        this.text = text;
        this.localDate = localDate;
    }

    public String getText( ){
        return text;
    }

    public LocalDate getLocalDate( ){
        return localDate;
    }
}
