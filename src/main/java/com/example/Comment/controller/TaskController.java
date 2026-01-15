package com.example.Comment.controller;

import com.example.Comment.dto.request.CreateTaskDto;
import com.example.Comment.dto.response.TaskDto;
import com.example.Comment.exception.custom.ResourceNotFoundException;
import com.example.Comment.mapper.TaskMapper;
import com.example.Comment.model.Project;
import com.example.Comment.model.Task;
import com.example.Comment.model.User;
import com.example.Comment.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task")
public class TaskController{
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    // create Task
    @PostMapping
    public void createTask(@Valid @RequestBody CreateTaskDto createTaskDto){
        taskService.createTask(createTaskDto);
    }

    // add User To Task
    @PostMapping("/{taskId}/user/{userId}")
    public void addUserToTask(@PathVariable Long taskId, @PathVariable Long userId){
        taskService.addUserToTask(taskId, userId);
    }

    // set Project to Task
    @PostMapping("/{taskId}/project/{projectId}")

    public void setProjectToTask(@PathVariable Long taskId, @PathVariable Long projectId){
        taskService.setProjectToTask(taskId, projectId);
    }

    // get all
    @GetMapping
    public List<TaskDto> getAllTask(){
        return taskService.getAllTask();
    }
}
