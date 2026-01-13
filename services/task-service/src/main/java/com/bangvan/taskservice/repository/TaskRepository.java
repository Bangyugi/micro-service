package com.bangvan.taskservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.bangvan.taskservice.model.Task;

@Repository
public interface TaskRepository extends MongoRepository<Task, String> {

    List<Task> findAllByAssigneeId(String assigneeId);

    Optional<Task> findByTaskId(String taskId);

}
