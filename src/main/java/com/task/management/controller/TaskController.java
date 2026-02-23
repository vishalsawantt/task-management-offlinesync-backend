package com.task.management.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.dto.CreateTaskRequest;
import com.task.management.dto.TaskUpdateRequest;
import com.task.management.entity.Task;
import com.task.management.services.TaskService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public Task createTask(@RequestBody CreateTaskRequest request) {
        return taskService.createTask(request);
    }

    @GetMapping
    public Page<Task> getTasks(
            @RequestParam(defaultValue = "0") int pageNo,
            @RequestParam(defaultValue = "10") int pageSize
    ) {
        return taskService.getAllTasks(pageNo, pageSize);
    }

    @GetMapping("/sync")
    public List<Task> sync(@RequestParam String lastSync) {
        return taskService.getTasksAfterSync(LocalDateTime.parse(lastSync));
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id,
                           @RequestBody TaskUpdateRequest request) {

        return taskService.updateTask(id, request);
    }

    @PostMapping("/bulk-sync")
    public List<Task> bulkSync(@RequestBody List<Task> tasks) {
        return taskService.bulkSync(tasks);
    }
}