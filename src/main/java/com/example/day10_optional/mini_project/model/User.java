package com.example.day10_optional.mini_project.model;

public class User {
    private Long id;
    private String email;
    private boolean active;

    public User(Long id, String email, boolean active) {
        this.id = id;
        this.email = email;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }
}
