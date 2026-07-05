package com.example.taskmanagement.repository.impl;

import com.example.taskmanagement.exception.BadRequestException;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.repository.TaskRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryTaskRepository implements TaskRepository {
    // Cơ sở dữ liệu giả lập trong RAM.
    private final List<Task> tasks = new ArrayList<>(List.of(
            new Task(1, "Task1", "Chuẩn bị tài liệu", "high", "todo", 1),
            new Task(2, "Task2", "Thiết kế API", "low", "todo", 1),
            new Task(3, "Task3", "Viết controller", "medium", "doing", 2),
            new Task(4, "Task4", "Viết service", "high", "todo", 2),
            new Task(5, "Task5", "Viết repository", "medium", "done", 3),
            new Task(6, "Task6", "Kiểm tra response", "low", "todo", 3),
            new Task(7, "Task7", "Kiểm tra status", "high", "doing", 1),
            new Task(8, "Task8", "Viết design.md", "medium", "done", 2),
            new Task(9, "Task9", "Test POST", "low", "todo", 3),
            new Task(10, "Task10", "Test DELETE", "high", "todo", 1)
    ));

    @Override
    public List<Task> findAll() {
        return tasks;
    }

    @Override
    public Task findById(int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Task save(Task task) {
        if (findById(task.getId()) != null) {
            throw new BadRequestException("Task với id này đã tồn tại");
        }
        tasks.add(task);
        return task;
    }

    @Override
    public Task save(int id, Task task) {
        Task oldTask = findById(id);
        if (oldTask == null) {
            return null;
        }
        oldTask.setTitle(task.getTitle());
        oldTask.setDescription(task.getDescription());
        oldTask.setPriority(task.getPriority());
        oldTask.setStatus(task.getStatus());
        oldTask.setAssignedTo(task.getAssignedTo());
        return oldTask;
    }

    @Override
    public Task deleteById(int id) {
        Task task = findById(id);
        if (task != null) {
            tasks.remove(task);
        }
        return task;
    }
}
