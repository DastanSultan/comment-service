package com.example.Comment.mapper;

import com.example.Comment.dto.response.UserDto;
import com.example.Comment.model.Project;
import com.example.Comment.model.Task;
import com.example.Comment.model.User;

import java.util.List;

public class UserMapper{
    public static UserDto userDto(User user){
        List<String> tasksName = user.getTasks()
                .stream()
                .map(Task ::getName)
                .toList();
        List<String> projectsName = user.getProjects()
                .stream()
                .map(Project ::getName)
                .toList();
        return new UserDto(user.getName(), user.getEmail(), user.getPassword(), tasksName, projectsName);
    }
}
