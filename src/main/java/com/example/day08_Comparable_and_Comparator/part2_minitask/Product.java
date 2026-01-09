package com.example.day08_Comparable_and_Comparator.part2_minitask;

import java.time.LocalDateTime;

public class Product {
    private long id;
    private String name;
    private double price;
    private LocalDateTime createdAt;

    public Product(long id, String name, double price, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", createdAt=" + createdAt +
                '}';
    }
}
