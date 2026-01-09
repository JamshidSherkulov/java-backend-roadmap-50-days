package com.example.day10_optional.part2_tasks.repository;

import java.util.Optional;

public interface CompanyRepository {
    Optional<String> findCompanyNameById(Long id);
}
