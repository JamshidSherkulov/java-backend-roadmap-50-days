package com.example.day07_java_collections.part1_minitask;

import java.util.*;

public class BackendMiniTaskPart1 {
    public static void main(String[] args) {
        // 1️⃣ Page visits (ordered, duplicates allowed)
        List<String> pageVisits = new ArrayList<>();
        pageVisits.add("HOME");
        pageVisits.add("LOGIN");
        pageVisits.add("HOME");

        // 2️⃣ Unique registered emails
        Set<String> registeredEmails = new HashSet<>();
        registeredEmails.add("a@mail.com");
        registeredEmails.add("b@mail.com");
        registeredEmails.add("a@mail.com"); // duplicate ignored

        // 3️⃣ Username -> Role mapping
        Map<String, String> userRoles = new HashMap<>();
        userRoles.put("jamshid", "ADMIN");
        userRoles.put("guest", "USER");

        // 4️⃣ Support ticket queue
        Queue<String> supportQueue = new ArrayDeque<>();
        supportQueue.add("Ticket#1: Login issue");
        supportQueue.add("Ticket#2: Payment failed");

        // 🔍 Print results
        System.out.println("Page Visits: " + pageVisits);
        System.out.println("Registered Emails: " + registeredEmails);
        System.out.println("User Roles: " + userRoles);
        System.out.println("Next Support Ticket: " + supportQueue.poll());
    }
}
