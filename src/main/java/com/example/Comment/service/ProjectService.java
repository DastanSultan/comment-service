package com.example.Comment.service;

import com.example.Comment.dto.request.CreateProjectDto;
import com.example.Comment.dto.response.ProjectDto;
import com.example.Comment.exception.custom.ResourceNotFoundException;
import com.example.Comment.mapper.ProjectMapper;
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
public class ProjectService{
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository, TaskRepository taskRepository, UserRepository userRepository){
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // create Project
    public Long createProject(CreateProjectDto createProjectDto){
        Project project = new Project(createProjectDto.getName());
        projectRepository.save(project);
        return project.getId();
    }

    // add Task to Project
    public void addTaskToPro(Long projectId, Long taskId){
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        project.addTask(task);
    }

    // add User to Project
    public void addUserToProject(Long projectId, Long userId){
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        project.addUser(user);
    }

    // get all
    public List<ProjectDto> getAll(){
        return projectRepository.findAll().stream().map(ProjectMapper::projectDto).toList();
    }

}
