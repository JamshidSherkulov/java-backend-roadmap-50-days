package com.example.day11_advanced_streams.mini_project;

import com.example.day11_advanced_streams.mini_project.service.AnalyticsService;
import com.example.day11_advanced_streams.model.Transactions;
import com.example.day11_advanced_streams.model.User;

import java.util.List;

public class TestMiniProject {
    // 📊 Transaction Analytics Engine (Backend Simulation)
    public static void main(String[] args) {
        List<User> users = List.of(
                new User("Ali", List.of(
                        new Transactions("Purchase", 100),
                        new Transactions("Refund", 50)
                )),
                new User("Sarah", List.of(
                        new Transactions("Purchase", 200),
                        new Transactions("Purchase", 150)
                ))
        );

        AnalyticsService analyticsService = new AnalyticsService();

        System.out.println("All transactions:");
        System.out.println(analyticsService.getAllTransactions(users));

        System.out.println("\nTotal amount:");
        System.out.println(analyticsService.getTotalAmount(users));

        System.out.println("\nMax transaction:");
        analyticsService.getMaxTransactionAmount(users).ifPresent(System.out::println);

        System.out.println("\nTotal amount by type:");
        System.out.println(analyticsService.getTotalAmountByType(users));

        System.out.println("\nTransaction count by type:");
        System.out.println(analyticsService.getTransactionCountByType(users));

        System.out.println("\nStatistics by type:");
        analyticsService.getStatisticsByType(users)
                .forEach((type, stats) -> {
                    System.out.println(type + " -> " + stats);
                });
    }
}
