package com.example.day10_optional.part2_tasks.exception;

public class CompanyNotFoundException extends RuntimeException{
    public CompanyNotFoundException() {
        super("Company not found for the user");
    }
}
