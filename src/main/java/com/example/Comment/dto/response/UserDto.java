package com.example.Comment.dto.response;

import java.util.ArrayList;
import java.util.List;

public class UserDto{
    private final String name;
    private final String email;
    private final String password;
    private final List<String> tasksName;
    private final List<String> projectsName;

    public UserDto(String name, String email, String password, List<String> tasksName, List<String> projectsName){
        this.name = name;
        this.email = email;
        this.password = password;
        this.tasksName = tasksName;
        this.projectsName = projectsName;
    }

    public String getName( ){
        return name;
    }

    public String getEmail( ){
        return email;
    }

    public String getPassword( ){
        return password;
    }

    public List<String> getTasksName( ){
        return tasksName;
    }

    public List<String> getProjectsName( ){
        return projectsName;
    }
}
