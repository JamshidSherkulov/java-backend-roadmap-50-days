package com.example.day11_advanced_streams.model;

import java.util.List;

public record User(String name, List<Transactions> transactions) { }
