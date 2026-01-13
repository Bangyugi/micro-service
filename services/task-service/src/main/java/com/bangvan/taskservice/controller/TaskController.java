package com.bangvan.taskservice.controller;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bangvan.taskservice.dto.CreateTaskRequest;
import com.bangvan.taskservice.dto.TaskResponse;
import com.bangvan.taskservice.dto.UpdateTaskRequest;
import com.bangvan.taskservice.service.TaskService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
public class TaskController {

    private final TaskService taskservice;
    
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@RequestBody CreateTaskRequest request) {
        TaskResponse taskResponse = taskservice.createTask(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(taskResponse);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable String taskId) {
        TaskResponse taskResponse = taskservice.getTaskById(taskId);
        return ResponseEntity.ok(taskResponse);
    }
    
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        List<TaskResponse> taskResponse = taskservice.getAllTasks();
        return ResponseEntity.ok(taskResponse);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable String taskId,
            @RequestBody UpdateTaskRequest request) {
        TaskResponse taskResponse = taskservice.updateTask(taskId, request);
        return ResponseEntity.ok(taskResponse);
    }
    
    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<TaskResponse>> getTasksByAssigneeId(@PathVariable String assigneeId) {
        List<TaskResponse> taskResponse = taskservice.getTasksByAssigneeId(assigneeId);
        return ResponseEntity.ok(taskResponse);
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<TaskResponse> deleteTask(@PathVariable String taskId) {
        TaskResponse taskResponse = taskservice.deleteTask(taskId);
        return ResponseEntity.ok(taskResponse);
    }
}

