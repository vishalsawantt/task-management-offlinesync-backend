package com.task.management.servicesimpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.task.management.dto.CreateTaskRequest;
import com.task.management.dto.TaskStatus;
import com.task.management.dto.TaskUpdateRequest;
import com.task.management.entity.Task;
import com.task.management.entity.Users;
import com.task.management.exception.ResourceNotFoundException;
import com.task.management.exception.UserNotFoundException;
import com.task.management.repository.TaskRepository;
import com.task.management.repository.UsersRepository;
import com.task.management.services.TaskService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepo;
    private final UsersRepository userRepo;

    /// Get logged in username helper
    private String getLoggedUsername() {
        return SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();
    }

    /// GET TASKS USER WISE
    @Override
    public Page<Task> getAllTasks(int pageNo, int pageSize) {

        String username = getLoggedUsername();

        Pageable pageable = PageRequest.of(pageNo, pageSize);

        return taskRepo.findByUserUsername(username, pageable);
    }

    /// SYNC USER WISE
    @Override
    public List<Task> getTasksAfterSync(LocalDateTime lastSync) {

        String username = getLoggedUsername();

        return taskRepo.findByUserUsernameAndUpdatedAtAfter(username, lastSync);
    }

    /// UPDATE TASK WITH SECURITY CHECK
    @Override
    public Task updateTask(Long id, TaskUpdateRequest request) {

        String username = getLoggedUsername();

        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        /// 🔐 Ownership check
        if (!task.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized access");
        }

        /// 🟢 Partial updates (only if provided)

        if (request.getTitle() != null && !request.getTitle().isBlank()) {
            task.setTitle(request.getTitle());
        }

        if (request.getDescription() != null && !request.getDescription().isBlank()) {
            task.setDescription(request.getDescription());
        }

        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }

        if (request.getRemarks() != null) {
            task.setRemarks(request.getRemarks());
        }

        task.setUpdatedAt(LocalDateTime.now());

        return taskRepo.save(task);
    }

    /// BULK SYNC WITH USER CHECK
    @Override
    public List<Task> bulkSync(List<Task> tasks) {

        String username = getLoggedUsername();

        List<Task> updatedTasks = new ArrayList<>();

        for (Task incoming : tasks) {

            Task existing = taskRepo.findById(incoming.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

            /// Security check
            if (!existing.getUser().getUsername().equals(username)) {
                throw new RuntimeException("Unauthorized access");
            }

            if (incoming.getStatus() != null)
                existing.setStatus(incoming.getStatus());

            if (incoming.getRemarks() != null)
                existing.setRemarks(incoming.getRemarks());

            existing.setUpdatedAt(LocalDateTime.now());

            updatedTasks.add(taskRepo.save(existing));
        }

        return updatedTasks;
    }

    /// CREATE TASK WITH USER
    @Override
    public Task createTask(CreateTaskRequest request) {

        String username = getLoggedUsername();

        Users user = userRepo.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setRemarks(request.getRemarks());
        task.setStatus(TaskStatus.PENDING);
        task.setUpdatedAt(LocalDateTime.now());
        task.setUser(user);

        return taskRepo.save(task);
    }
}