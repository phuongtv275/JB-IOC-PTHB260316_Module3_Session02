package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.request.RoleUpdateRequest;
import com.example.taskmanagement.dto.request.UserRequest;
import com.example.taskmanagement.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    List<UserResponse> findAllUsers(String search);

    UserResponse findUserById(int id);

    UserResponse createUser(UserRequest request);

    UserResponse updateUser(int id, UserRequest request);

    UserResponse updateUserRole(int id, RoleUpdateRequest request);

    void deleteUserById(int id);
}
