package com.example.Comment.mapper;

import com.example.Comment.dto.response.CommentDto;
import com.example.Comment.model.Comment;

public class CommentMapper{

    public static CommentDto commentDto(Comment comment){
        return new CommentDto(comment.getText(), comment.getLocalDate());
    }
}
