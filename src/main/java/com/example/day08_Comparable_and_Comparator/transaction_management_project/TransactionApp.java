package com.example.day08_Comparable_and_Comparator.transaction_management_project;

import java.time.LocalDateTime;
import java.util.*;

public class TransactionApp {
    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(
                1, "Salary", 2500, "INCOME",
                LocalDateTime.now().minusDays(5)
        ));

        transactions.add(new Transaction(
                2, "Rent", 900, "EXPENSE",
                LocalDateTime.now().minusDays(2)
        ));

        transactions.add(new Transaction(
                3, "Groceries", 120, "EXPENSE",
                LocalDateTime.now().minusDays(1)
        ));

        transactions.add(new Transaction(
                4, "Freelance", 600, "INCOME",
                LocalDateTime.now().minusHours(5)
        ));

        transactions.add(new Transaction(
                5, "Coffee", 5, "EXPENSE",
                LocalDateTime.now().minusHours(5)
        ));

        runDemo(transactions);
    }

    private static void runDemo(List<Transaction> transactions) {
        System.out.println("Natural order (oldest first):");
        transactions.stream()
                .sorted()
                .forEach(System.out::println);

        // Sorted by amount (ASC)
//        System.out.println("\nSorted by amount (ASC):");
//        transactions.stream()
//                .sorted(Comparator.comparing(Transaction::getAmount))
//                .forEach(System.out::println);
//        // Sort by amount (DESC)
//        System.out.println("\nSorted by amount (DESC):");
//        transactions.stream()
//                .sorted(Comparator.comparing(Transaction::getAmount).reversed())
//                .forEach(System.out::println);
//
//        // Sort by newest first
//        System.out.println("\nSorted by date (newest first):");
//        transactions.stream()
//                .sorted(Comparator.comparing(Transaction::getCreatedAt).reversed())
//                .forEach(System.out::println);
//
//        // Multi-level Sorting (Professional)
//        // Type (INCOME first)
//        // Amount (DESC)
//        System.out.println("\nSorted by type, then amount DESC:");
//        transactions.stream()
//                .sorted(
//                        Comparator
//                                .comparing(Transaction::getType)
//                                .thenComparing(Transaction::getAmount).reversed()
//                )
//                .forEach(System.out::println);
    }

    private static List<Transaction> sortTransactions(
            List<Transaction> transactions,
            String sortBy
    ) {
        return switch (sortBy) {
            case "amount" ->
                transactions.stream()
                        .sorted(Comparator.comparing(Transaction::getAmount))
                        .toList();
            case "type" ->
                transactions.stream()
                        .sorted(Comparator.comparing(Transaction::getType))
                        .toList();

            case "date" ->
                transactions.stream()
                        .sorted(Comparator.comparing(Transaction::getCreatedAt).reversed())
                        .toList();
            default -> transactions;
        };
    }
}
