package com.example.day02_advanced_generics.entity;

public class Company extends BaseEntity {
    private String companyName;

    public Company(Long id, String companyName) {
        this.id = id;
        this.companyName = companyName;
    }

    @Override
    public String toString() {
        return "Company{id=" + id + ", name='" + companyName + "'}";
    }
}
