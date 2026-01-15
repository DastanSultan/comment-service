package com.example.Comment.controller;

import com.example.Comment.dto.request.CreateUserDto;
import com.example.Comment.dto.response.UserDto;
import com.example.Comment.exception.custom.ResourceNotFoundException;
import com.example.Comment.model.Comment;
import com.example.Comment.model.Project;
import com.example.Comment.model.Task;
import com.example.Comment.model.User;
import com.example.Comment.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController{
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    // create User
    @PostMapping
    public void createUser(@Valid @RequestBody CreateUserDto createUserDto){
        userService.createUser(createUserDto);
    }

    // add Task to User
    @PostMapping("/{userId}/task/{taskId}")
    public void addTaskToUser(@PathVariable Long userId,@PathVariable Long taskId){
        userService.addTaskToUser(userId, taskId);
    }

    // add Project to User
    @PostMapping("/{userId}/project/{projectId}")
    public void addProject(@PathVariable Long userId, @PathVariable Long projectId){
        userService.addProject(userId, projectId);
    }

    // add Comment to User
    @PostMapping("/{userId}/comment/{commentId}")
    public void addComment(@PathVariable Long userId, @PathVariable Long commentId){
        userService.addComment(userId, commentId);
    }

    // get all
    @GetMapping
    public List<UserDto> getAll(){
        return userService.getAll();
    }
}
