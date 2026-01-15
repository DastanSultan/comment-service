package com.example.Comment.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "comments")
public class Comment{

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;

    @Column(nullable = false)
    private String text;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private LocalDate localDate = LocalDate.now();

    protected Comment(){}
    public Comment(String text){
        this.text = text;
    }

    public void setUser(User user){
        this.user = user;
    }

    public Long getId( ){
        return id;
    }

    public String getText( ){
        return text;
    }


    public User getUser( ){
        return user;
    }

    public LocalDate getLocalDate( ){
        return localDate;
    }
}
