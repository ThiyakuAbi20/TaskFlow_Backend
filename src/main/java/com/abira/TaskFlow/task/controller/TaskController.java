package com.abira.TaskFlow.task.controller;

import com.abira.TaskFlow.task.dto.TaskRequest;
import com.abira.TaskFlow.task.entity.Task;
import com.abira.TaskFlow.task.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.abira.TaskFlow.task.dto.TaskResponse;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {


    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }


    //read
    @GetMapping
    public List<Task> getAllTasks() {

        return taskService.findAll();
    }

    //create
    @PostMapping
    public Task createTask(@Valid @RequestBody TaskRequest taskRequest) {

        return taskService.createTask(taskRequest);
    }

    //read by ID
    @GetMapping("/{id}")
    public TaskResponse getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    //update by id
    @PutMapping("/{id}")
    public Task updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest taskRequest
    ) {
        return taskService.updateTask(id, taskRequest);
    }

    //delete by id
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {

        taskService.deleteById(id);
    }

}
