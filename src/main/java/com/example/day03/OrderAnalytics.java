package com.example.day03;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderAnalytics {
    // -------------------------------
    // 1) Top Spenders (Top 3 userIds by total PAID amount)
    // -------------------------------

    public static List<String> topSpenders(List<Order> orders) {
        return orders.stream()
        // Keep only paid orders (we don't count unpaid/cancelled)
                .filter(o -> "PAID".equals(o.status()))
        // Group by userId and sum the amount per user
        // Result type: Map<String userId, Double totalSpent>
                .collect(Collectors.groupingBy(
                        Order::userId,
                        Collectors.summarizingDouble(Order::amount)
                ))
        // Convert map to stream of entries so we can sort by totalSpent
                .entrySet().stream()
        // Sort by total spent descending
                .sorted(
                        Comparator.comparingDouble(
                                (Map.Entry<String, DoubleSummaryStatistics> e) ->
                                        e.getValue().getSum()
                        ).reversed()
                )       // Pick top 3 users
                .limit(3)
        // Extract only userId (the key)
                .map(Map.Entry::getKey)
        // Convert to List<String>
                .toList();
    }


    // -------------------------------
    // 2) Average Order Value (AOV) for PAID orders only
    // -------------------------------
    public static double averageOrderValuePaid(List<Order> orders) {
        return orders.stream()
                .filter(o -> "PAID".equals(o.status()))
                // Use primitive stream to avoid boxing and allow average()
                .mapToDouble(Order::amount)
                .average()
                // Empty list safe: if no PAID orders, return 0.0
                .orElse(0.0);
    }

    // -------------------------------
    // 3) Item Popularity (item -> purchase count) for PAID orders
    // -------------------------------
    public static Map<String, Long> itemPopularity(List<Order> orders) {
        return orders.stream()
                .filter(o -> "PAID".equals(o.status()))
        // items() is List<String>, so each order produces a stream of items
        // flatMap flattens Stream<List<String>> -> Stream<String>
                .flatMap(o -> o.items().stream())
        // group same item names and count occurrences
                .collect(Collectors.groupingBy(
                        item -> item,
                        Collectors.counting()
                ));
    }

    // -------------------------------
    // 4) User Order Summary (userId -> List<Order>) for PAID orders
    // -------------------------------

    public static Map<String, List<Order>> userOrderSummary(List<Order> orders) {
        return orders.stream()
                .filter(o -> "PAID".equals(o.status()))
                .collect(Collectors.groupingBy(Order::userId));
    }

    // -------------------------------
    // 5) High Value Orders (PAID only, amount > 500, sorted desc by amount)
    // -------------------------------
    public static List<Order> highValueOrders(List<Order> orders) {
        return orders.stream()
                .filter(o -> "PAID".equals(o.status()))
                .filter(o -> o.amount() > 500)
                .sorted(Comparator.comparingDouble(Order::amount).reversed())
                .toList();
    }

    // =========================================================
    // BONUS 1: OrderDTO mapping (map + constructor reference)
    // =========================================================
    public record OrderDTO(String id, String userId, double amount) {}

    public static List<OrderDTO> paidOrderDtos(List<Order> orders) {
        return orders.stream()
                .filter(o -> "PAID".equals(o.status()))
                // map each Order -> OrderDTO (only required fields)
                .map(o -> new OrderDTO(o.id(), o.userId(), o.amount()))
                .toList();
    }
    // =========================================================
    // BONUS 2: Partitioning (whales vs regular) on PAID orders
    // whales: amount > 1000
    // =========================================================
    public static Map<Boolean, List<Order>> whalesVsRegular(List<Order> orders) {
        return orders.stream()
                .filter(o -> "PAID".equals(o.status()))
                .collect(Collectors.partitioningBy(o -> o.amount() > 1000));
    }


    // =========================================================
    // Tiny test main
    // =========================================================
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("o1", "u1", "PAID", 120.0, List.of("apple", "banana")),
                new Order("o2", "u2", "PAID", 800.0, List.of("apple", "laptop")),
                new Order("o3", "u1", "PENDING", 999.0, List.of("banana")),
                new Order("o4", "u3", "PAID", 1500.0, List.of("laptop", "mouse")),
                new Order("o5", "u2", "PAID", 300.0, List.of("apple")),
                new Order("o6", "u4", "CANCELLED", 2000.0, List.of("tv"))
        );

        System.out.println("1) Top Spenders: " + topSpenders(orders));
        System.out.println("2) AOV (PAID): " + averageOrderValuePaid(orders));
        System.out.println("3) Item Popularity: " + itemPopularity(orders));
        System.out.println("4) User Order Summary: " + userOrderSummary(orders));
        System.out.println("5) High Value Orders: " + highValueOrders(orders));

        System.out.println("\nBONUS 1) Paid OrderDTOs: " + paidOrderDtos(orders));
        System.out.println("BONUS 2) Whales vs Regular: " + whalesVsRegular(orders));
    }
}
