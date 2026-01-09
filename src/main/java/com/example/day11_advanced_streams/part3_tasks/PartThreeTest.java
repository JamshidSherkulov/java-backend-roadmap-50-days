package com.example.day11_advanced_streams.part3_tasks;

import com.example.day11_advanced_streams.model.Transactions;
import com.example.day11_advanced_streams.model.User;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartThreeTest {
    public static void main(String[] args) {
        List<User> users = List.of(
                new User("Ali", List.of(
                        new Transactions("Purchase", 100),
                        new Transactions("Refund", 50)
                )),
                new User("Sara", List.of(
                        new Transactions("Purchase", 200),
                        new Transactions("Purchase", 150)
                ))
        );

        // ✅ TASK 1 — Group transactions by type
        Map<String, List<Transactions>> transactionsByType =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .collect(Collectors.groupingBy(Transactions::type));

        transactionsByType.forEach((type, transactions) -> {
            System.out.println(type + ": " + transactions);
        });

        // ✅ TASK 2 — Count transactions by type
        Map<String, Long> countByType =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .collect(Collectors.groupingBy(
                                Transactions::type,
                                Collectors.counting()
                        ));
        countByType.forEach((type, count) -> {
            System.out.println(type + " -> " + count);
        });

        // ✅ TASK 3 — Total amount by transaction type (VERY IMPORTANT)
        Map<String, Integer> totalAmountByType =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .collect(Collectors.groupingBy(
                                Transactions::type,
                                Collectors.summingInt(Transactions::amount)
                        ));

        totalAmountByType.forEach((type, totalAmount) -> {
            System.out.println(type + " -> " + totalAmount);
        });

        // ✅ TASK 4 — Extract ONLY amounts per type
        Map<String, List<Integer>> amountsByType =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .collect(Collectors.groupingBy(
                                Transactions::type,
                                Collectors.mapping(
                                        Transactions::amount,
                                        Collectors.toList()
                                )
                        ));
        // Purchase → [100, 200, 150]
        // Refund   → [50]

        // ✅ TASK 5 — Split transactions into expensive vs cheap
        Map<Boolean, List<Transactions>> expensiveTransactions =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .collect(Collectors.partitioningBy(
                                t -> t.amount() > 100
                        ));
        // 📌 Output:
        //    true → expensive transactions
        //    false → cheap transactions

        // ✅ TASK 6 — Full statistics per transaction type (ADVANCED)
        Map<String, IntSummaryStatistics> statsByType =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .collect(Collectors.groupingBy(
                                Transactions::type,
                                Collectors.summarizingInt(Transactions::amount)
                        ));

        // Usage
        System.out.println("Using stats-----------------------------");
        statsByType.forEach((type, stats) -> {
            System.out.println(type + " -> " + stats.getSum());
        });
    }
}
