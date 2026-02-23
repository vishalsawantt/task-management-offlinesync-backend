package com.task.management.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.task.management.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
	Page<Task> findByUserUsername(String username, Pageable pageable);

	List<Task> findByUserUsernameAndUpdatedAtAfter(String username, LocalDateTime time);
	

}

