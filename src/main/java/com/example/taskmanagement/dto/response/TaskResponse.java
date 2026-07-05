package com.example.taskmanagement.dto.response;

public class TaskResponse {
    private int id;
    private String title;
    private String description;
    private String priority;
    private String status;
    private int assignedTo;

    public TaskResponse(int id, String title, String description, String priority, String status, int assignedTo) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.assignedTo = assignedTo;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public int getAssignedTo() {
        return assignedTo;
    }
}
