package com.example.day11_advanced_streams.part1_tasks.test;

import com.example.day11_advanced_streams.model.Transactions;
import com.example.day11_advanced_streams.model.User;

import java.util.List;

public class TestPartOne {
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



        // ✅ TASK 1 — Get ALL transactions (flattening)
        List<Transactions> allTransactions =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .toList();

        System.out.println(allTransactions);

        // ✅ TASK 2 — Get ALL transaction amounts
        List<Integer> allTransactionAmounts =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .map(Transactions::amount)
                        .toList();
        System.out.println(allTransactionAmounts);

        //✅ TASK 3 — Get DISTINCT transaction types
        List<String> types =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .map(Transactions::type)
                        .distinct()
                        .toList();
        System.out.println(types);

        // 🔥 BONUS TASK — Only “Purchase” transactions
        List<Transactions> purchase =
                users.stream()
                        .flatMap(user -> user.transactions().stream())
                        .filter(transaction -> transaction.type().equals("Purchase"))
                        .toList();


    }
}
