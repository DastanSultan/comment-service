package com.example.Comment.service;

import com.example.Comment.dto.request.CreateUserDto;
import com.example.Comment.dto.response.UserDto;
import com.example.Comment.exception.custom.ResourceNotFoundException;
import com.example.Comment.mapper.UserMapper;
import com.example.Comment.model.*;
import com.example.Comment.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional

public class UserService{
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final CommentRepository commentRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, TaskRepository taskRepository, ProjectRepository projectRepository, CommentRepository commentRepository, RoleRepository roleRepository){
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.commentRepository = commentRepository;
        this.roleRepository = roleRepository;
    }

    // user create
    public void createUser(CreateUserDto createUserDto){
        User user = new User(createUserDto.getName(), createUserDto.getEmail(), createUserDto.getPassword());
        Role role = roleRepository.findByName(createUserDto.getRoleName())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));
        user.addRole(role);
        userRepository.save(user);
    }

    // add Task to User
    public void addTaskToUser(Long userId, Long taskId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        user.addTask(task);
    }


    // add Project to User
    public void addProject(Long userId, Long projectId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
        user.addProject(project);
    }

    // add Comment to User
    public void addComment(Long userId, Long commentId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));
        user.addComment(comment);
    }


    // get all
    public List<UserDto> getAll(){
        return userRepository.findAll().stream().map(UserMapper::userDto).toList();
    }
}
