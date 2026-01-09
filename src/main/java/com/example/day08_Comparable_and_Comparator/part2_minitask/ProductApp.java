package com.example.day08_Comparable_and_Comparator.part2_minitask;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProductApp {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        products.add(new Product(
                1,
                "Laptop",
                1200.0,
                LocalDateTime.now().minusDays(2)
        ));

        products.add(new Product(
                2,
                "Mouse",
                25.0,
                LocalDateTime.now().minusDays(1)
        ));

        products.add(new Product(
                3,
                "Keyboard",
                75.0,
                LocalDateTime.now().minusDays(3)
        ));

        products.add(new Product(
                4,
                "Monitor",
                300.0,
                LocalDateTime.now()
        ));

        products.add(new Product(
                5,
                "USB Cable",
                25.0,
                LocalDateTime.now().minusHours(5)
        ));

        // Sort by price (ascending)
//        products.sort(Comparator.comparing(Product::getPrice));
//        System.out.println("\nSorted by price (ASC):");
//        products.forEach(System.out::println);

        // Sort by price (descending)
//        products.sort(Comparator.comparing(Product::getPrice).reversed());
//        System.out.println("\nSorted by price (DESC):");
//        products.forEach(System.out::println);

        // Sort by date (newest first)
//        products.sort(
//                Comparator.comparing(Product::getCreatedAt).reversed()
//        );
//        System.out.println("\nSorted by date (Newest first):");
//        products.forEach(System.out::println);

        // Multi-level sorting (IMPORTANT)
//        products.sort(
//                Comparator
//                        .comparing(Product::getPrice)
//                        .thenComparing(Product::getName)
//        );
//        System.out.println("\nSorted by price, then name:");
//        products.forEach(System.out::println);

        // Stream-based sorting (non-mutating)
//        List<Product> sortedByPriceDesc =
//                products.stream()
//                        .sorted(Comparator.comparing(Product::getPrice).reversed())
//                        .toList();
//
//        System.out.println("\nStream sorted (price DESC):");
//        sortedByPriceDesc.forEach(System.out::println);

        // Dynamic sorting (REAL backend task)
    }

    public static List<Product> sortProducts(
            List<Product> products,
            String sortBy
    ) {
        return switch (sortBy) {
            case "price" ->
                products.stream()
                        .sorted(Comparator.comparing(Product::getPrice).reversed())
                        .toList();

            case "date" ->
                products.stream()
                        .sorted(Comparator.comparing(Product::getCreatedAt).reversed())
                        .toList();

            case "name" ->
                products.stream()
                        .sorted(Comparator.comparing(Product::getName))
                        .toList();

            default -> products;
        };
    }
}
