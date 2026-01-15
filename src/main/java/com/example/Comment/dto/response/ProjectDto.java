package com.example.Comment.dto.response;

import java.util.List;

public class ProjectDto{

    private String name;
    private List<String> tasksName;
    private List<String> usersName;

    public ProjectDto(String name,List<String> tasksName, List<String> usersName ){
        this.name = name;
        this.tasksName = tasksName;
        this.usersName = usersName;
    }

    public String getName( ){
        return name;
    }

    public List<String> getTasksName( ){
        return tasksName;
    }

    public List<String> getUsersName( ){
        return usersName;
    }
}
