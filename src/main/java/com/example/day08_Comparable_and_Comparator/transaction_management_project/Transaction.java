package com.example.day08_Comparable_and_Comparator.transaction_management_project;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;

public class Transaction implements Comparable<Transaction> {
    private long id;
    private String description;
    private double amount;
    private String type; // INCOME / EXPENSE
    private LocalDateTime createdAt;

    public Transaction(long id, String description, double amount, String type, LocalDateTime createdAt) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.type = type;
        this.createdAt = createdAt;
    }


    public long getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public int compareTo(Transaction o) {
        int result = this.createdAt.compareTo(o.createdAt);
        if (result == 0) {
            return Long.compare(this.id, o.id);
        }
        return result;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", amount=" + amount +
                ", type='" + type + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
