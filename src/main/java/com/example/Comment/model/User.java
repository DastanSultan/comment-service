package com.example.Comment.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
public class User implements UserDetails{
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true)
    private  String email;

    @Column(nullable = false)
    private  String password;

    @ManyToMany
    @JoinTable(name = "user_task",
    joinColumns = @JoinColumn(name = "user_id"),
    inverseJoinColumns = @JoinColumn(name = "task_id"))
    private List<Task> tasks = new ArrayList<>();

    @ManyToMany
    @JoinTable(name = "user_project",
    joinColumns = @JoinColumn(name = "user_id"),
    inverseJoinColumns = @JoinColumn(name = "project_id"))
    private List<Project> projects = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private List<Comment> comments = new ArrayList<>();

    @ManyToMany(mappedBy = "users")
    private List<Role> roles = new ArrayList<>();


    protected User(){
    }
    public User(String name, String email, String password){
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // security
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(){
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getName())).toList();
    }

    @Override
    public String getUsername(){
        return email;
    }

    @Override
    public boolean isAccountNonExpired( ){
        return false;
    }

    @Override
    public boolean isAccountNonLocked( ){
        return false;
    }

    @Override
    public boolean isCredentialsNonExpired( ){
        return false;
    }

    @Override
    public boolean isEnabled( ){
        return false;
    }


    // Business logic

    public void addTask(Task task){
        if (!tasks.contains(task)){
            tasks.add(task);
            if (!task.getUsers().contains(this)){
                task.addUser(this);
            }
        }
    }

    public void addProject(Project project){
        if (!projects.contains(project)){
            projects.add(project);
            if (!project.getUsers().contains(this)){
                project.addUser(this);
            }
        }
    }

    public void addComment(Comment comment){
        if (!comments.contains(comment)){
            comments.add(comment);
            if (comment.getUser() != this){
                comment.setUser(this);
            }
        }
    }

    public void addRole(Role role){
        if (!roles.contains(role)){
            roles.add(role);
            if (!role.getUsers().contains(this)){
                role.addUser(this);
            }
        }
    }

    public Long getId( ){
        return id;
    }

    public String getEmail( ){
        return email;
    }

    public String getPassword( ){
        return password;
    }

    public String getName( ){
        return name;
    }

    public List<Task> getTasks( ){
        return tasks;
    }

    public List<Project> getProjects( ){
        return projects;
    }

    public List<Comment> getComments( ){
        return comments;
    }

    public List<Role> getRoles( ){
        return roles;
    }
}
