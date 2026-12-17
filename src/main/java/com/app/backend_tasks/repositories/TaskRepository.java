package com.app.backend_tasks.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.backend_tasks.models.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
