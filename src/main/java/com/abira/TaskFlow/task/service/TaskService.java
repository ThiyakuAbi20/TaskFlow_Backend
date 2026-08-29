package com.abira.TaskFlow.task.service;

import com.abira.TaskFlow.exception.TaskNotFoundException;
import com.abira.TaskFlow.task.dto.TaskRequest;
import com.abira.TaskFlow.task.dto.TaskResponse;
import com.abira.TaskFlow.task.entity.Task;
import com.abira.TaskFlow.task.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Get all tasks
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    // Create task
    public Task createTask(TaskRequest taskRequest) {

        Task task = new Task();

        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());

        return taskRepository.save(task);
    }

    // Get task by ID
    public TaskResponse getTaskById(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException(
                                "Task not found with id: " + id
                        )
                );

        return new TaskResponse(
                task.getTaskId(),
                task.getTitle(),
                task.getDescription()
        );
    }

    // Update task
    public Task updateTask(Long id, TaskRequest taskRequest) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException(
                                "Task not found with id: " + id
                        )
                );

        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());

        return taskRepository.save(task);
    }

    // Delete task
    public void deleteById(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException(
                                "Task not found with id: " + id
                        )
                );

        taskRepository.delete(task);
    }
}