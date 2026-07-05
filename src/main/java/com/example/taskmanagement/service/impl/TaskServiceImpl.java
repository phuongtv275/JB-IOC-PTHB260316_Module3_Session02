package com.example.taskmanagement.service.impl;

import com.example.taskmanagement.dto.request.TaskRequest;
import com.example.taskmanagement.dto.request.TaskStatusUpdateRequest;
import com.example.taskmanagement.dto.response.TaskResponse;
import com.example.taskmanagement.exception.BadRequestException;
import com.example.taskmanagement.exception.ResourceNotFoundException;
import com.example.taskmanagement.mapper.TaskMapper;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.repository.TaskRepository;
import com.example.taskmanagement.repository.UserRepository;
import com.example.taskmanagement.service.TaskService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskMapper taskMapper;

    public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.taskMapper = taskMapper;
    }

    @Override
    public List<TaskResponse> findAllTasks(String search, String priority) {
        return taskRepository.findAll().stream()
                .filter(task -> search == null || search.isBlank()
                        || task.getTitle().toLowerCase().contains(search.toLowerCase()))
                .filter(task -> priority == null || priority.isBlank()
                        || priority.equalsIgnoreCase(task.getPriority()))
                .map(taskMapper::toResponse)
                .toList();
    }

    @Override
    public List<TaskResponse> findTasksByUser(int userId, String priority) {
        validateExistingUser(userId);
        return taskRepository.findAll().stream()
                .filter(task -> task.getAssignedTo() == userId)
                .filter(task -> priority == null || priority.isBlank()
                        || priority.equalsIgnoreCase(task.getPriority()))
                .map(taskMapper::toResponse)
                .toList();
    }

    @Override
    public TaskResponse findTaskById(int id) {
        return taskMapper.toResponse(getTaskOrThrow(id));
    }

    @Override
    public TaskResponse createTask(TaskRequest request) {
        validateAssignedUser(request.getAssignedTo());
        Task task = taskRepository.save(taskMapper.toEntity(request));
        return taskMapper.toResponse(task);
    }

    @Override
    public TaskResponse updateTask(int id, TaskRequest request) {
        getTaskOrThrow(id);
        validateAssignedUser(request.getAssignedTo());
        Task task = taskRepository.save(id, taskMapper.toEntity(request));
        return taskMapper.toResponse(task);
    }

    @Override
    public TaskResponse updateTaskStatus(int id, TaskStatusUpdateRequest request) {
        Task task = getTaskOrThrow(id);
        task.setStatus(request.getStatus());
        return taskMapper.toResponse(task);
    }

    @Override
    public TaskResponse assignTask(int taskId, int userId) {
        Task task = getTaskOrThrow(taskId);
        validateAssignedUser(userId);
        task.setAssignedTo(userId);
        return taskMapper.toResponse(task);
    }

    @Override
    public void deleteTaskById(int id) {
        Task task = taskRepository.deleteById(id);
        if (task == null) {
            throw new ResourceNotFoundException("Không tìm thấy task với id: " + id);
        }
    }

    private Task getTaskOrThrow(int id) {
        Task task = taskRepository.findById(id);
        if (task == null) {
            throw new ResourceNotFoundException("Không tìm thấy task với id: " + id);
        }
        return task;
    }

    private void validateAssignedUser(int userId) {
        if (userRepository.findById(userId) == null) {
            throw new BadRequestException("User được giao việc không tồn tại");
        }
    }

    private void validateExistingUser(int userId) {
        if (userRepository.findById(userId) == null) {
            throw new ResourceNotFoundException("Không tìm thấy user với id: " + userId);
        }
    }
}
