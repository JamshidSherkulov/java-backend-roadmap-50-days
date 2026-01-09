package com.example.day02_advanced_generics;

import com.example.day02_advanced_generics.entity.BaseEntity;
import com.example.day02_advanced_generics.entity.User;
import com.example.day02_advanced_generics.service.CompanyService;
import com.example.day02_advanced_generics.service.UserService;
import com.example.day02_advanced_generics.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

public class Test02 {
    public static void main(String[] args) {
        UserService userService = new UserService();
        CompanyService companyService = new CompanyService();

        userService.printGenericType();
        companyService.printGenericType();

        List<User> users = new ArrayList<>();
        users.add(new User(1L, "Jamshid"));
        users.add(new User(2L, "Backend Dev"));

        System.out.println("Sum of user IDs: " +
                CollectionUtils.sumIds(users));

        List<BaseEntity> entities = new ArrayList<>();
        CollectionUtils.addUser(entities);

        System.out.println("Entities: " + entities);
    }
}
