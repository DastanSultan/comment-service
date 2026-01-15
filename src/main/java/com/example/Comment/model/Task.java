package com.example.Comment.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tasks")
public class Task{

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    @ManyToMany(mappedBy = "tasks")
    private List<User> users = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "tasks")
    private Project project;

    protected Task(){}
    public Task(String name, String description){
        this.name = name;
        this.description = description;
    }

    //================Begin Business logic

    public void addUser(com.example.Comment.model.User user){
        if (!users.contains(user)){
            users.add(user);
            if (!user.getTasks().contains(this)){
                user.addTask(this);
            }
        }
    }

    public void setProject(Project project){
        this.project = project;
    }

    public Long getId( ){
        return id;
    }

    public String getName( ){
        return name;
    }

    public String getDescription( ){
        return description;
    }

    public List<User> getUsers( ){
        return users;
    }

    public Project getProject( ){
        return project;
    }
}
