package com.abira.TaskFlow.task.service;

import com.abira.TaskFlow.exception.TaskNotFoundException;
import com.abira.TaskFlow.task.dto.TaskRequest;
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

    public List<Task> findAll() {

        return taskRepository.findAll();
    }


    public Task createTask(TaskRequest taskRequest) {

        Task task = new Task();

        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());

        return taskRepository.save(task);
    }

    public Task getTaskById(Long id) {
        // findById returns an Optional. orElseThrow handles the missing case.
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
    }

    public Task updateTask(Long id, Task taskDetails) {

        Task task = getTaskById(id);

        task.setTitle(taskDetails.getTitle());
        task.setDescription((taskDetails.getDescription()));

        return taskRepository.save(task);
    }

    public void deleteById(Long id) {

        Task task = getTaskById(id);

        taskRepository.delete(task);
    }



}
