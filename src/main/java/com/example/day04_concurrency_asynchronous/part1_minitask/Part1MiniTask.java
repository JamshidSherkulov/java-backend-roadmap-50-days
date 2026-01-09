package com.example.day04_concurrency_asynchronous.part1_minitask;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Part1MiniTask {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 5; i++) {
            int taskId = i;

            executorService.submit(() -> {
                System.out.println(
                        "Task " + taskId +
                        " running on " + Thread.currentThread().getName()
                );

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            });

        }
        executorService.shutdown();
    }
}
