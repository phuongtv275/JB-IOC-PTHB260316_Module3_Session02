package com.example.taskmanagement.repository.impl;

import com.example.taskmanagement.exception.BadRequestException;
import com.example.taskmanagement.model.User;
import com.example.taskmanagement.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryUserRepository implements UserRepository {
    // Cơ sở dữ liệu giả lập trong RAM.
    private final List<User> users = new ArrayList<>(List.of(
            new User(1, "an", "an@example.com", "admin"),
            new User(2, "binh", "binh@example.com", "user"),
            new User(3, "chi", "chi@example.com", "user")
    ));

    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public User findById(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public User save(User user) {
        if (findById(user.getId()) != null) {
            throw new BadRequestException("User với id này đã tồn tại");
        }
        users.add(user);
        return user;
    }

    @Override
    public User save(int id, User user) {
        User oldUser = findById(id);
        if (oldUser == null) {
            return null;
        }
        oldUser.setUsername(user.getUsername());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        return oldUser;
    }

    @Override
    public User deleteById(int id) {
        User user = findById(id);
        if (user != null) {
            users.remove(user);
        }
        return user;
    }
}
