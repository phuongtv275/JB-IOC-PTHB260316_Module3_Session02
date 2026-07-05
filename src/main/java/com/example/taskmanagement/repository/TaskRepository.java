package com.example.taskmanagement.repository;

import com.example.taskmanagement.model.Task;

import java.util.List;

public interface TaskRepository {
    List<Task> findAll();

    Task findById(int id);

    Task save(Task task);

    Task save(int id, Task task);

    Task deleteById(int id);
}
