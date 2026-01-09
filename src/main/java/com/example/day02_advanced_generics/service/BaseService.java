package com.example.day02_advanced_generics.service;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public abstract class BaseService<T> {
    public void printGenericType() {
        Type superClass = getClass().getGenericSuperclass();

        if (superClass instanceof ParameterizedType parameterizedType) {

            Class<?> entityClass =
                    (Class<?>) parameterizedType.getActualTypeArguments()[0];

            System.out.println("Service handles entity: " + entityClass.getSimpleName());

        } else {
            System.out.println("No generic type information available.");
        }

    }
}
