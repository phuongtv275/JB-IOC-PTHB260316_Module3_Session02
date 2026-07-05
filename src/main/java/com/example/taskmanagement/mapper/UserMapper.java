package com.example.taskmanagement.mapper;

import com.example.taskmanagement.dto.request.UserRequest;
import com.example.taskmanagement.dto.response.UserResponse;
import com.example.taskmanagement.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserRequest request) {
        return new User(request.getId(), request.getUsername(), request.getEmail(), request.getRole());
    }

    public UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getRole());
    }
}
