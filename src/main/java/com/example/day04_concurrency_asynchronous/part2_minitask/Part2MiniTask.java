package com.example.day04_concurrency_asynchronous.part2_minitask;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Part2MiniTask {
    public static void main(String[] args) throws Exception {
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Callable<String> loadUserProfile = (() -> {
            Thread.sleep(2000); // Simulate backend work
            return "User profile loaded";
        });

        Future<String> future = executorService.submit(loadUserProfile);

        while (!future.isDone()) {
            System.out.println("Loading...");
            Thread.sleep(500);
        }

        String result = future.get();
        System.out.println(result);

        executorService.shutdown();
    }
}
