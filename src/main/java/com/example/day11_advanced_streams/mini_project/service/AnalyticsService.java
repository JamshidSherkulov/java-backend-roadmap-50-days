package com.example.day11_advanced_streams.mini_project.service;

import com.example.day11_advanced_streams.model.Transactions;
import com.example.day11_advanced_streams.model.User;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class AnalyticsService {
    // 1️⃣ Get all transactions
    public List<Transactions> getAllTransactions(List<User> users) {
        return users.stream()
                .flatMap(user -> user.transactions().stream())
                .toList();
    }

    // 2️⃣ Total transaction amount
    public int getTotalAmount(List<User> users) {
        return users.stream()
                .flatMap(user -> user.transactions().stream())
                .map(Transactions::amount)
                .reduce(0, Integer::sum);
    }

    // 3️⃣ Highest transaction amount
    public Optional<Integer> getMaxTransactionAmount(List<User> users) {
        return users.stream()
                .flatMap(user -> user.transactions().stream())
                .map(Transactions::amount)
                .reduce(Integer::max);
    }

    // 4️⃣ Total amount grouped by transaction type
    public Map<String, Integer> getTotalAmountByType(List<User> users) {
        return users.stream()
                .flatMap(user -> user.transactions().stream())
                .collect(Collectors.groupingBy(
                        Transactions::type,
                        Collectors.summingInt(Transactions::amount)
                ));
    }

    // 5️⃣ Count transactions by type
    public Map<String, Long> getTransactionCountByType(List<User> users) {
        return users.stream()
                .flatMap(user -> user.transactions().stream())
                .collect(Collectors.groupingBy(
                        Transactions::type,
                        Collectors.counting()
                ));
    }

    // 6️⃣ Full statistics per type (advanced analytics)
    public Map<String, IntSummaryStatistics> getStatisticsByType(List<User> users) {
        return users.stream()
                .flatMap(user -> user.transactions().stream())
                .collect(Collectors.groupingBy(
                        Transactions::type,
                        Collectors.summarizingInt(Transactions::amount)
                ));
    }
}
