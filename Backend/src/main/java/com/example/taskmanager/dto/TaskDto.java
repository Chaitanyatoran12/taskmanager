package com.example.taskmanager.dto;

import lombok.Data;

@Data
public class TaskDto {
    private Long id;
    private String title;
    private String description;
    private String status;            // String representation of Task.Status
    private Long assignedToUserId;    // Maps to Task.assignedToUser.id
}
