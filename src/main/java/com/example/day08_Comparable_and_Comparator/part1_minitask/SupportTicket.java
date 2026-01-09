package com.example.day08_Comparable_and_Comparator.part1_minitask;


import java.time.LocalDateTime;

public class SupportTicket implements Comparable<SupportTicket> {
    private long id;
    private String title;
    private LocalDateTime createdAt;


    public SupportTicket(long id, String title, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public int compareTo(SupportTicket other) {
        // 1️⃣ Compare by createdAt (older first)
        int result = this.createdAt.compareTo(other.createdAt);

        // 2️⃣ If same time, compare by id
        if (result == 0) {
            return Long.compare(this.id, other.id);
        }

        return result;
    }

    @Override
    public String toString() {
        return "Ticket{id=" + id +
                ", title='" + title + '\'' +
                ", createdAt=" + createdAt + '}';
    }

}
