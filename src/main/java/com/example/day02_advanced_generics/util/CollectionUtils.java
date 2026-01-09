package com.example.day02_advanced_generics.util;

import com.example.day02_advanced_generics.entity.BaseEntity;
import com.example.day02_advanced_generics.entity.User;
import com.example.day02_advanced_generics.service.BaseService;

import java.util.List;

public class CollectionUtils {

    // Read-only (extends)
    public static double sumIds(List<? extends BaseEntity> list) {
        return list.stream()
                .mapToLong(BaseEntity::getId)
                .sum();

    }

    // Write allowed (super)
    public static void addUser(List<? super User> list) {
        list.add(new User(99L, "Generated User"));
    }
}
