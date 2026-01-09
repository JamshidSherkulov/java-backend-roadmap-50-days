package com.example.day02_advanced_generics.repository;

import com.example.day02_advanced_generics.entity.BaseEntity;

import java.util.ArrayList;
import java.util.List;

public class BaseRepository<T extends BaseEntity> {
    protected List<T> store = new ArrayList<>();

    public void save(T entity) {
        store.add(entity);
    }

    public List<T> findAll() {
        return store;
    }
}
