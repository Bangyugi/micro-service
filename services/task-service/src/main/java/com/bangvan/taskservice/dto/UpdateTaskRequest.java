package com.bangvan.taskservice.dto;

import java.time.LocalDateTime;

import com.bangvan.taskservice.util.TaskPriority;
import com.bangvan.taskservice.util.TaskStatus;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTaskRequest {
    private String taskId;
    private String title;
    private String description;
    private TaskStatus status; 
    private TaskPriority priority;
    private LocalDateTime dueDate;
}
