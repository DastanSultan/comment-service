package com.example.Comment.mapper;

import com.example.Comment.dto.response.ProjectDto;
import com.example.Comment.model.Project;
import com.example.Comment.model.Task;
import com.example.Comment.model.User;

import java.util.List;

public class ProjectMapper{

    public static ProjectDto projectDto(Project project){
        List<String> tasksName = project.getTasks()
                .stream()
                .map(Task ::getName)
                .toList();
        List<String> usersName = project.getUsers()
                .stream()
                .map(User ::getName)
                .toList();
        return new ProjectDto(project.getName(), tasksName, usersName);
    }
}
