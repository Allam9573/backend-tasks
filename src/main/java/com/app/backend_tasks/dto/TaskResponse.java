package com.app.backend_tasks.dto;

public class TaskResponse {

    private Long taskId;
    private String title;
    private String description;
    private boolean completed;

    public TaskResponse(Long taskId, String title, String description, boolean completed) {
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.completed = completed;
    }

    public Long getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

}
