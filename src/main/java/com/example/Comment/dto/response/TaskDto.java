package com.example.Comment.dto.response;

import java.util.List;

public class TaskDto{
    private final String name;
    private final String description;
    private final List<String> usersName;
    private final String projectName;

    public TaskDto(String name, String description, List<String> usersName, String projectName){
        this.name = name;
        this.description = description;
        this.usersName = usersName;
        this.projectName = projectName;
    }

    public String getName( ){
        return name;
    }

    public String getDescription( ){
        return description;
    }

    public List<String> getUsersName( ){
        return usersName;
    }

    public String getProjectName( ){
        return projectName;
    }
}
