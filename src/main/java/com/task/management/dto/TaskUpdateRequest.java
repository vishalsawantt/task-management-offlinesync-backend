package com.task.management.dto;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter
public class TaskUpdateRequest {

	private String title;
    private String description;
    private TaskStatus status;
    private String remarks;
}