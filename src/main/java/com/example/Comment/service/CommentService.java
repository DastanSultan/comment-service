package com.example.Comment.service;

import com.example.Comment.dto.request.CreateCommentDto;
import com.example.Comment.dto.response.CommentDto;
import com.example.Comment.exception.custom.ResourceNotFoundException;
import com.example.Comment.mapper.CommentMapper;
import com.example.Comment.model.Comment;
import com.example.Comment.model.User;
import com.example.Comment.repository.CommentRepository;
import com.example.Comment.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CommentService{
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;

    public CommentService(CommentRepository commentRepository, UserRepository userRepository){
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
    }

    // create comment
    public Long createComment(CreateCommentDto createCommentDto){
        Comment comment = new Comment(createCommentDto.getText());
        commentRepository.save(comment);
        return comment.getId();
    }

    // add comment to user
    public void addCommentToUser(Long commentId, Long userId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));
        user.addComment(comment);
    }

    // get all
    public List<CommentDto> getAllComment(){
        return commentRepository.findAll().stream().map(CommentMapper::commentDto).toList();
    }
}
