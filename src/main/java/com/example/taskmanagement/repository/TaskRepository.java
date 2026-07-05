package com.example.taskmanagement.repository;

import com.example.taskmanagement.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    // Dữ liệu giả lập trong RAM.
    private final List<Task> tasks = new ArrayList<>(List.of(
            new Task(1, "Task1", "Chuẩn bị tài liệu", "high", 1),
            new Task(2, "Task2", "Thiết kế API", "low", 1),
            new Task(3, "Task3", "Viết controller", "medium", 2),
            new Task(4, "Task4", "Viết service", "high", 2),
            new Task(5, "Task5", "Viết repository", "medium", 3),
            new Task(6, "Task6", "Kiểm tra response", "low", 3),
            new Task(7, "Task7", "Kiểm tra status", "high", 1),
            new Task(8, "Task8", "Viết design.md", "medium", 2),
            new Task(9, "Task9", "Test POST", "low", 3),
            new Task(10, "Task10", "Test DELETE", "high", 1)
    ));

    public List<Task> findAll() {
        return tasks;
    }

    public Task findById(int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Task save(Task task) {
        tasks.add(task);
        return task;
    }

    public Task save(int id, Task task) {
        Task oldTask = findById(id);
        if (oldTask == null) {
            return null;
        }
        oldTask.setTitle(task.getTitle());
        oldTask.setDescription(task.getDescription());
        oldTask.setPriority(task.getPriority());
        oldTask.setAssignedTo(task.getAssignedTo());
        return oldTask;
    }

    public Task deleteById(int id) {
        Task task = findById(id);
        if (task != null) {
            tasks.remove(task);
        }
        return task;
    }
}
