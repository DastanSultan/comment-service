package com.example.Comment.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projects")
public class Project{

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "project")
    private List<Task> tasks = new ArrayList<>();

    @ManyToMany(mappedBy = "projects")
    private List<User> users = new ArrayList<>();

    protected Project(){}
    public Project(String name){
        this.name = name;
    }
    //================Begin Business logic
    public void addTask(Task task){
        if (!tasks.contains(task)){
            tasks.add(task);
            if (task.getProject() != this){
                task.setProject(this);
            }
        }
    }

    public void addUser(User user){
        if (!users.contains(user)){
            users.add(user);
            if (!user.getProjects().contains(this)){
                user.addProject(this);
            }
        }
    }




    //===================Begin Getters

    public Long getId( ){
        return id;
    }

    public String getName( ){
        return name;
    }

    public List<Task> getTasks( ){
        return tasks;
    }

    public List<User> getUsers( ){
        return users;
    }
}
