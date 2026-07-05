package com.example.taskmanagement.repository;

import com.example.taskmanagement.model.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {
    // Dữ liệu giả lập trong RAM.
    private final List<User> users = List.of(
            new User(1, "an", "an@example.com", "admin"),
            new User(2, "binh", "binh@example.com", "user"),
            new User(3, "chi", "chi@example.com", "user")
    );

    public List<User> findAll() {
        return users;
    }

    public User findById(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
