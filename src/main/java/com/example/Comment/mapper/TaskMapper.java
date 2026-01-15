package com.example.Comment.mapper;

import com.example.Comment.dto.response.TaskDto;
import com.example.Comment.model.Task;
import com.example.Comment.model.User;

import java.util.List;

public class TaskMapper{

    public static TaskDto taskDto(Task task){
        List<String> userName = task.getUsers()
                .stream()
                .map(User ::getName)
                .toList();
        return new TaskDto(task.getName(), task.getDescription(), userName, task.getProject().getName());
    }
}
