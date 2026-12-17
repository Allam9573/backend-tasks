package com.app.backend_tasks.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.app.backend_tasks.dto.TaskRequest;
import com.app.backend_tasks.dto.TaskResponse;
import com.app.backend_tasks.models.Task;
import com.app.backend_tasks.repositories.TaskRepository;
import com.app.backend_tasks.service.TaskService;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public TaskResponse createTask(TaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescripcion(request.getDescription());
        task.setCompleted(false);
        Task taskSaved = this.taskRepository.save(task);
        return convertToResponse(taskSaved);
    }

    @Override
    public List<TaskResponse> allTasks() {
        return this.taskRepository.findAll().stream().map(this::convertToResponse).toList();
    }

    @Override
    public TaskResponse updateTask(Long id, TaskRequest request) {
        Task task = this.taskRepository.findById(id).orElse(null);
        if (task != null) {
            task.setTitle(request.getTitle());
            task.setDescripcion(request.getDescription());
            Task taskUpdated = this.taskRepository.save(task);
            return convertToResponse(taskUpdated);
        } else {
            return null;
        }
    }

    @Override
    public boolean deleteTask(Long id) {
        Task task = this.taskRepository.findById(id).orElse(null);
        if (task != null) {
            this.taskRepository.delete(task);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public TaskResponse findTask(Long id) {
        return this.taskRepository.findById(id).map(this::convertToResponse).orElse(null);
    }

    private TaskResponse convertToResponse(Task task) {
        return new TaskResponse(task.getTaskId(), task.getTitle(), task.getDescripcion(), task.isCompleted());
    }

}
