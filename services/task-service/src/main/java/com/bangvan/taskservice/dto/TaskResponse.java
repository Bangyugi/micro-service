package com.bangvan.taskservice.dto;

import java.time.LocalDateTime;

import com.bangvan.taskservice.util.TaskPriority;
import com.bangvan.taskservice.util.TaskStatus;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {
    private String taskId;
    private String title;
    private String description;
    private String creatorId;
    private String assigneeId;
    private TaskStatus status; 
    private TaskPriority priority;
    private LocalDateTime dueDate;
}
