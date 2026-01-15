package com.example.Comment.controller;

import com.example.Comment.dto.request.CreateCommentDto;
import com.example.Comment.dto.response.CommentDto;
import com.example.Comment.exception.custom.ResourceNotFoundException;
import com.example.Comment.mapper.CommentMapper;
import com.example.Comment.model.Comment;
import com.example.Comment.model.User;
import com.example.Comment.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comment")
public class CommentController{
    private final CommentService commentService;

    public CommentController(CommentService commentService){
        this.commentService = commentService;
    }

    // create comment
    @PostMapping
    public void createComment(@Valid @RequestBody CreateCommentDto createCommentDto){
        commentService.createComment(createCommentDto);
    }

    // add comment to user
    @PostMapping("/{commentId}/user/{userId}")
    public void addCommentToUser(@PathVariable Long commentId, @PathVariable Long userId){
        commentService.addCommentToUser(commentId, userId);
    }

    // get all
    @GetMapping
    public List<CommentDto> getAllComment(){
        return commentService.getAllComment();
    }
}
