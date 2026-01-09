package com.example.day10_optional.part1_tasks;

import java.util.Optional;

public class OptionalPartOneDemo {
    public static void main(String[] args) {

        // Simulate nullable input (change this value to test)
        String username = " jamshid ";

        // String username = null;
        // String username = "  ";

        // ---------------------------------------------------
        // 🧩 Task 1 — Create Optional safely
        // ---------------------------------------------------
        Optional<String> usernameOpt = Optional.ofNullable(username);

        // ---------------------------------------------------
        // 🧩 Task 2 — Read value safely (ifPresent)
        // ---------------------------------------------------
        usernameOpt.ifPresent(value ->
                System.out.println("Username is provided: " + value)
        );

        // ---------------------------------------------------
        // 🧩 Task 3 — Transform value (map)
        // ---------------------------------------------------
        Optional<String> upperUsername =
                usernameOpt.map(String::toUpperCase);

        upperUsername.ifPresent(value ->
                System.out.println("Uppercase value: " + value)
        );

        // ---------------------------------------------------
        // 🧩 Task 4 — Filter invalid values
        // (reject empty or short usernames)
        // ---------------------------------------------------
        Optional<String> validUsername =
                usernameOpt
                        .map(String::trim)
                        .filter(val -> !val.isEmpty())
                        .filter(val -> val.length() >= 4);
        validUsername.ifPresent(value ->
                System.out.println("Valid username: " + value)
        );

        // ---------------------------------------------------
        // 🧩 Task 5 — Provide default value (orElse)
        // ---------------------------------------------------
        String nameOrGuest = validUsername.orElse("Guest");
        System.out.println("Final username (orElse) " + nameOrGuest);

        // ---------------------------------------------------
        // 🧩 Task 6 — Lazy default value (orElseGet)
        // ---------------------------------------------------
        String lazyDefault =
                validUsername.orElseGet(OptionalPartOneDemo::generateGuestName);
        System.out.println("Final username (orElseGet): " + lazyDefault);


        // ---------------------------------------------------
        // 🧩 Task 7 — Fail fast (orElseThrow)
        // ---------------------------------------------------
        try {
            String requiredUsername =
                    validUsername.orElseThrow(
                            () -> new IllegalArgumentException("Username is required")
                    );
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }

        // ---------------------------------------------------
        // 🧩 Task 8 — Chain everything (clean & professional)
        // ---------------------------------------------------
        Optional.ofNullable(username)
                .map(String::trim)
                .filter(user -> !user.isEmpty())
                .filter(user -> user.length() >= 4)
                .map(String::toUpperCase)
                .ifPresentOrElse(
                        value -> System.out.println("CHAIN RESULT: " + value),
                        () -> System.out.println("CHAIN RESULT: " + generateGuestName())
                );
    }

    // Helper method for orElseGet
    private static String generateGuestName() {
        System.out.println("Generating guest name...");
        return "Guest_" + System.currentTimeMillis();
    }
}
