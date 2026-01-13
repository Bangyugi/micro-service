package com.bangvan.taskservice.service;

import java.util.List;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.bangvan.taskservice.dto.CreateTaskRequest;
import com.bangvan.taskservice.dto.UpdateTaskRequest;
import com.bangvan.taskservice.event.UserRequestEvent;
import com.bangvan.taskservice.event.UserResponseEvent;
import com.bangvan.taskservice.exception.ResourceNotFoundException;
import com.bangvan.taskservice.dto.TaskResponse;
import com.bangvan.taskservice.model.Task;
import com.bangvan.taskservice.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final RabbitTemplate rabbitTemplate;

    private TaskResponse mapToResponse(Task task) {
        return TaskResponse.builder()
        .taskId(task.getTaskId())
        .title(task.getTitle())
        .description(task.getDescription())
        .assigneeId(task.getAssigneeId())
        .creatorId(task.getCreatorId())
        .status(task.getStatus())
        .priority(task.getPriority())
        .dueDate(task.getDueDate())
        .build();
    }


    public TaskResponse createTask(CreateTaskRequest request) {
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .creatorId(request.getCreatorId())
                .status(request.getStatus())
                .priority(request.getPriority())
                .dueDate(request.getDueDate())
                .build();

        if (request.getAssigneeUsername() != null ) {
            UserRequestEvent userRequest = new UserRequestEvent(request.getAssigneeUsername());
            UserResponseEvent userResponse = (UserResponseEvent) rabbitTemplate.convertSendAndReceive("user.exchange",
                    "user.queue", userRequest);
            if(userResponse.getIsExists() == false) {
                throw new ResourceNotFoundException("User", "username", request.getAssigneeUsername());
            }
            task.setAssigneeId(userResponse.getUserId());
        }

        Task savedTask = taskRepository.save(task);
        return mapToResponse(savedTask);
    }
    
    public TaskResponse getTaskById(String taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "taskId", taskId));
        return mapToResponse(task);
    }

    public List<TaskResponse> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream().map(this::mapToResponse).toList();
    }

    public List<TaskResponse> getTasksByAssigneeId(String assigneeId) {
        List<Task> tasks = taskRepository.findAllByAssigneeId(assigneeId);
        return tasks.stream().map(this::mapToResponse).toList();
    }

    public TaskResponse updateTask(String taskId, UpdateTaskRequest request) {
        Task task = taskRepository.findByTaskId(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "taskId", taskId));

        if (request.getTitle() != null) {
            task.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }
        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }
        if (request.getPriority() != null) {
            task.setPriority(request.getPriority());
        }
        if (request.getDueDate() != null) {
            task.setDueDate(request.getDueDate());
        }
   
        Task savedTask = taskRepository.save(task);
        return mapToResponse(savedTask);
    }

    public TaskResponse deleteTask(String taskId) {
          Task task = taskRepository.findByTaskId(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "taskId", taskId));
        taskRepository.delete(task);
        return mapToResponse(task);
    }
    

}
