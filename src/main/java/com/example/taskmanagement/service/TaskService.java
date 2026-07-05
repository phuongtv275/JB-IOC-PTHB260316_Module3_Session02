package com.example.taskmanagement.service;

import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserService userService;

    public TaskService(TaskRepository taskRepository, UserService userService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
    }

    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }

    public Task createTask(Task task) {
        if (userService.findUserById(task.getAssignedTo()) == null) {
            return null;
        }
        return taskRepository.save(task);
    }

    public Task updateTask(int id, Task task) {
        return taskRepository.save(id, task);
    }

    public Task deleteTaskById(int id) {
        return taskRepository.deleteById(id);
    }
}
