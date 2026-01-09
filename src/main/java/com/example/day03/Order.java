package com.example.day03;

import java.util.List;

public record Order(
        String id,
        String userId,
        String status,
        double amount,
        List<String> items
) {
}
