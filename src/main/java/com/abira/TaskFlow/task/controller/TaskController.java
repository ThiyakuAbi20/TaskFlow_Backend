package com.abira.TaskFlow.task.controller;

import com.abira.TaskFlow.task.entity.Task;
import com.abira.TaskFlow.task.repository.TaskRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    //read
    @GetMapping
    public List<Task> getAllTask() {

        return taskRepository.findAll();
    }

    //create
    @PostMapping
    public Task createTask(Task task) {

        return taskRepository.save(task);
    }

    //read by ID
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable int id) {

        return taskRepository.findById((long) id).orElse(null);
    }

    //update by id
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable int id, Task taskDetails) {

        Task task = taskRepository.findById((long) id).orElse(null);

        if(task != null) {
            task.setTitle(taskDetails.getTitle());
            task.setDescription(taskDetails.getDescription());
            return taskRepository.save(task);
        }

        return null;
    }

    //delete by id
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable int id) {

        taskRepository.deleteById((long) id);
    }

}
