package com.example.taskmanagement.service.impl;

import com.example.taskmanagement.dto.request.RoleUpdateRequest;
import com.example.taskmanagement.dto.request.UserRequest;
import com.example.taskmanagement.dto.response.UserResponse;
import com.example.taskmanagement.exception.ResourceNotFoundException;
import com.example.taskmanagement.mapper.UserMapper;
import com.example.taskmanagement.model.User;
import com.example.taskmanagement.repository.UserRepository;
import com.example.taskmanagement.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public List<UserResponse> findAllUsers(String search) {
        return userRepository.findAll().stream()
                .filter(user -> search == null || search.isBlank()
                        || user.getUsername().toLowerCase().contains(search.toLowerCase()))
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse findUserById(int id) {
        return userMapper.toResponse(getUserOrThrow(id));
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        User user = userRepository.save(userMapper.toEntity(request));
        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse updateUser(int id, UserRequest request) {
        User user = userRepository.save(id, userMapper.toEntity(request));
        if (user == null) {
            throw new ResourceNotFoundException("Không tìm thấy user với id: " + id);
        }
        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse updateUserRole(int id, RoleUpdateRequest request) {
        User user = getUserOrThrow(id);
        user.setRole(request.getRole());
        return userMapper.toResponse(user);
    }

    @Override
    public void deleteUserById(int id) {
        User user = userRepository.deleteById(id);
        if (user == null) {
            throw new ResourceNotFoundException("Không tìm thấy user với id: " + id);
        }
    }

    private User getUserOrThrow(int id) {
        User user = userRepository.findById(id);
        if (user == null) {
            throw new ResourceNotFoundException("Không tìm thấy user với id: " + id);
        }
        return user;
    }
}
