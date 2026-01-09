package com.example.day10_optional.part2_tasks.modul;

public class User {
    private Long id;
    private String email;
    private boolean active;
    private Long companyId;

    public User(Long id, String email, boolean active, Long companyId) {
        this.id = id;
        this.email = email;
        this.active = active;
        this.companyId = companyId;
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

    public Long getCompanyId() {
        return companyId;
    }
}
