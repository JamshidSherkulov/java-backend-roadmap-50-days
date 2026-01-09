package com.example.day10_optional.part2_tasks;

import com.example.day10_optional.part2_tasks.controller.UserController;
import com.example.day10_optional.part2_tasks.repository.CompanyRepository;
import com.example.day10_optional.part2_tasks.repository.InMemoryCompanyRepository;
import com.example.day10_optional.part2_tasks.repository.InMemoryUserRepository;
import com.example.day10_optional.part2_tasks.repository.UserRepository;
import com.example.day10_optional.part2_tasks.service.UserService;

public class TestPart2 {
    public static void main(String[] args) {
        UserRepository userRepository = new InMemoryUserRepository();
        CompanyRepository companyRepository = new InMemoryCompanyRepository();
        UserService userService = new UserService(userRepository, companyRepository);
        UserController userController = new UserController(userService);

        // ✅ Active user
        System.out.println(userController.getUser("active@test.com"));

        // ❌ Inactive user
        // System.out.println(controller.getUser("inactive@test.com"));

        // ❌ Not found
        // System.out.println(controller.getUser("missing@test.com"));

        // ✅ flatMap demo
        System.out.println(userService.getUserCompanyName(1L));
    }
}
