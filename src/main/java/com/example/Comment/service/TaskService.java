package com.example.Comment.service;

import com.example.Comment.dto.request.CreateTaskDto;
import com.example.Comment.dto.response.TaskDto;
import com.example.Comment.exception.custom.ResourceNotFoundException;
import com.example.Comment.mapper.TaskMapper;
import com.example.Comment.model.Project;
import com.example.Comment.model.Task;
import com.example.Comment.model.User;
import com.example.Comment.repository.ProjectRepository;
import com.example.Comment.repository.TaskRepository;
import com.example.Comment.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class TaskService{
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository, ProjectRepository projectRepository){
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
    }

    // create Task
    public void createTask(CreateTaskDto createTaskDto){
        Task task = new Task(createTaskDto.getName(), createTaskDto.getDescription());
        taskRepository.save(task);
    }

    // add User To Task
    public void addUserToTask(Long taskId, Long userId){
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        task.addUser(user);
    }

    // set Project to Task
    public void setProjectToTask(Long taskId, Long projectId){
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
        project.addTask(task);
    }

    // get all
    public List<TaskDto> getAllTask(){
        return taskRepository.findAll().stream().map(TaskMapper::taskDto).toList();
    }
}
