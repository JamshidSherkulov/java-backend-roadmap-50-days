package com.example.day04_concurrency_asynchronous.part3_minitask;

import java.util.concurrent.CompletableFuture;

public class AsyncPipelineTask {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        CompletableFuture<Void> pipeline =
                CompletableFuture
                        .supplyAsync(() -> fetchUserData())
                        .thenApply(userData -> generateReport(userData))
                        .thenAccept(report -> sendEmail(report));

        pipeline.join();

        long end = System.currentTimeMillis();
        System.out.println("Total time " + (end - start) + " ms");
    }

    static String fetchUserData() {
        sleep(2000);
        System.out.println("User data fetched");
        return "User: Jamshid";
    }

    static String generateReport(String userData) {
        sleep(3000);
        System.out.println("Report generated for: " + userData);
        return "Report for " + userData;
    }

    static void sendEmail(String report) {
        sleep(1000);
        System.out.println("Email sent with " + report);
    }

    static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
