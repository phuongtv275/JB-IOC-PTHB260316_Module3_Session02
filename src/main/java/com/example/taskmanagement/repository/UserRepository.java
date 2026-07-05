package com.example.taskmanagement.repository;

import com.example.taskmanagement.model.User;

import java.util.List;

public interface UserRepository {
    List<User> findAll();

    User findById(int id);

    User save(User user);

    User save(int id, User user);

    User deleteById(int id);
}
