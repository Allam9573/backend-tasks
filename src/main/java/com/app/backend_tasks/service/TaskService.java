package com.app.backend_tasks.service;

import java.util.List;

import com.app.backend_tasks.dto.TaskRequest;
import com.app.backend_tasks.dto.TaskResponse;

public interface TaskService {

    TaskResponse createTask(TaskRequest request);

    List<TaskResponse> allTasks();

    TaskResponse updateTask(Long id, TaskRequest request);

    boolean deleteTask(Long id);

    TaskResponse findTask(Long id);


}
