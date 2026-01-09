package com.example.day07_java_collections.mini_project;

import java.util.*;

public class ActivityTracker {
    // Collections (simulate backend memory storage)
    private static final List<String> pageVisits = new ArrayList<>();
    private static final Set<String> users = new HashSet<>();
    private static final Map<String, String> userRoles = new HashMap<>();
    private static final Map<String, List<String>> userActivities = new HashMap<>();
    private static final Queue<String> supportTickets = new ArrayDeque<>();

    public static void main(String[] args) {
        registerUser("jamshid", "ADMIN");
        registerUser("guest", "USER");

        visitPage("jamshid", "HOME");
        visitPage("jamshid", "DASHBOARD");
        visitPage("guest", "HOME");

        createSupportTicket("Login not working");
        createSupportTicket("Payment failed");

        processSupportTicket();

        printAnalytics();
    }

    // ---------------- Backend-like methods ----------------
    private static void registerUser(String username, String role) {
        users.add(username);
        userRoles.put(username, role);
        userActivities.put(username, new ArrayList<>());
    }

    private static void visitPage(String username, String page) {
        pageVisits.add(page);
        userActivities.get(username).add("Visited: " + page);
    }

    private static void createSupportTicket(String ticket) {
        supportTickets.add(ticket);
    }

    private static void processSupportTicket() {
        String ticket = supportTickets.poll();
        System.out.println("Processing ticket: " + ticket);
    }

    private static void printAnalytics() {
        System.out.println("\n--- ANALYTICS REPORT ---");

        System.out.println("Registered Users: " + users);
        System.out.println("User Roles: " + userRoles);
        System.out.println("Page Visits: " + pageVisits);

        System.out.println("\nUser Activities:");
        for (Map.Entry<String, List<String>> entry : userActivities.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\nPending Support Tickets: " + supportTickets);
    }
}
