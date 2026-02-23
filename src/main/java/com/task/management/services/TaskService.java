package com.task.management.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;

import com.task.management.dto.CreateTaskRequest;
import com.task.management.dto.TaskUpdateRequest;
import com.task.management.entity.Task;

public interface TaskService {

    Page<Task> getAllTasks(int pageNo, int pageSize);

    List<Task> getTasksAfterSync(LocalDateTime lastSync);

    Task updateTask(Long id, TaskUpdateRequest request);

    List<Task> bulkSync(List<Task> tasks);
    
    Task createTask(CreateTaskRequest request);
}
