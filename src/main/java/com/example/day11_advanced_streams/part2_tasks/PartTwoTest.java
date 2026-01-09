package com.example.day11_advanced_streams.part2_tasks;


import com.example.day11_advanced_streams.model.Transactions;
import com.example.day11_advanced_streams.model.User;

import java.util.List;
import java.util.Optional;

public class PartTwoTest {
    public static void main(String[] args) {
        List<User> users = List.of(
                new User("Ali", List.of(
                        new Transactions("Refund", 50)
                )),
                new User("Sara", List.of(
                        new Transactions("Purchase", 200),
                        new Transactions("Purchase", 150)
                ))
        );

        // ✅ TASK 1 — Total transaction amount (MOST IMPORTANT)
        int totalAmount =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .mapToInt(Transactions::amount)
                        .reduce(0, Integer::sum);
        System.out.println("Total Amount: " + totalAmount);

        // ✅ TASK 2 — Highest transaction amount
        Optional<Integer> maxAmount =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .map(Transactions::amount)
                        .reduce(Integer::max);

        maxAmount.ifPresent(System.out::println);

        // ✅ TASK 3 — Lowest transaction amount
        Optional<Integer> minAmount =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .map(Transactions::amount)
                        .reduce(Integer::min);
        minAmount.ifPresent(System.out::println);

        // ✅ TASK 4 — Count total transactions (concept check)
        long count =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .count();
        System.out.println("Total transactions: " + count);

        // ✅ TASK 5 — Combine all transaction types into ONE string
        String combinedTypes =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .map(Transactions::type)
                        .distinct()
                        .reduce("", (a, b) -> a.isEmpty() ? b : a + ", " + b);
        System.out.println("Combined types: " + combinedTypes);
    }
}
