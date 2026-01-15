package com.example.Comment.controller;

import com.example.Comment.dto.request.CreateProjectDto;
import com.example.Comment.dto.response.ProjectDto;
import com.example.Comment.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project")
public class ProjectController{
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService){
        this.projectService = projectService;
    }

    // add Task to Project
    @PostMapping("/{projectId}/task/{taskId}")
    public void addTaskToPro(@PathVariable Long projectId, @PathVariable Long taskId){
        projectService.addTaskToPro(projectId, taskId);
    }

    // add User to Project
    @PostMapping("/{projectId}/user/{userId}")
    public void addUserToProject(@PathVariable Long projectId, @PathVariable Long userId){
        projectService.addUserToProject(projectId, userId);
    }

    // get all
    @GetMapping
    public List<ProjectDto> getAll(){
        return projectService.getAll();
    }
    // create Project
    @PostMapping
    public ResponseEntity<Void> createProject(@RequestBody CreateProjectDto createProjectDto){
        projectService.createProject(createProjectDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


}
