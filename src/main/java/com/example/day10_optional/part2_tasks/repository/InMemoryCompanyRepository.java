package com.example.day10_optional.part2_tasks.repository;

import java.util.Map;
import java.util.Optional;

public class InMemoryCompanyRepository implements CompanyRepository {
    private final Map<Long, String> companies = Map.of(
            100L, "OpenAI",
            200L, "Inactive company"
    );

    @Override
    public Optional<String> findCompanyNameById(Long id) {
        return Optional.ofNullable(companies.get(id));
    }
}
