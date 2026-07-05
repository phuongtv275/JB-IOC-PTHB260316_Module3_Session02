package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.request.TaskRequest;
import com.example.taskmanagement.dto.request.TaskStatusUpdateRequest;
import com.example.taskmanagement.dto.response.TaskResponse;

import java.util.List;

public interface TaskService {
    List<TaskResponse> findAllTasks(String search, String priority);

    List<TaskResponse> findTasksByUser(int userId, String priority);

    TaskResponse findTaskById(int id);

    TaskResponse createTask(TaskRequest request);

    TaskResponse updateTask(int id, TaskRequest request);

    TaskResponse updateTaskStatus(int id, TaskStatusUpdateRequest request);

    TaskResponse assignTask(int taskId, int userId);

    void deleteTaskById(int id);
}
