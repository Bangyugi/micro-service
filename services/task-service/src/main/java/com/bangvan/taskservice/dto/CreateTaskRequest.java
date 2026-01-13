package com.bangvan.taskservice.dto;

import java.time.LocalDateTime;

import com.bangvan.taskservice.util.TaskPriority;
import com.bangvan.taskservice.util.TaskStatus;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateTaskRequest {
    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    @NotBlank(message = "CreatorId is required")
    private String creatorId;
    @NotBlank(message = "Assignee username is required")
    private String assigneeUsername;
    @Builder.Default
    private TaskStatus status = TaskStatus.NEW;
    @NotBlank(message = "Priority is required")
    private TaskPriority priority;
    @NotBlank(message = "Due date is required")
    private LocalDateTime dueDate;
}
