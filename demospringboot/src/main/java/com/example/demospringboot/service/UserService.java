package com.example.demospringboot.service;

import com.example.demospringboot.entity.User;
import java.util.List;

public interface UserService<T extends User> {

    List<T> findAll();
    T findById(Long id);
    T save(T user);
    void delete(Long id);
}
