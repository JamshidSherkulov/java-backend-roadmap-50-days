package com.example.day08_Comparable_and_Comparator.part1_minitask;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TicketAppTest {
    public static void main(String[] args) {
        List<SupportTicket> tickets = new ArrayList<>();

        tickets.add(new SupportTicket(
                3,
                "Login issue",
                LocalDateTime.now().minusHours(2)
        ));
        tickets.add(new SupportTicket(
                1,
                "Payment failure",
                LocalDateTime.now().minusHours(5)
        ));
        tickets.add(new SupportTicket(
                2,
                "Account locked",
                LocalDateTime.now().minusHours(2)
        ));

        System.out.println("Before sorting:");
        tickets.forEach(System.out::println);

        Collections.sort(tickets);

        System.out.println("\nAfter sorting (natural order):");
        tickets.forEach(System.out::println);
    }
}
