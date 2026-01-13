package com.bangvan.taskservice.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.bangvan.taskservice.util.TaskPriority;
import com.bangvan.taskservice.util.TaskStatus;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "tasks")
public class Task {
    @Id
    private String taskId;
    private String title;
    private String description;
    private String creatorId;
    private String assigneeId;
    private TaskStatus status; 
    private TaskPriority priority;
    private LocalDateTime dueDate;
}
