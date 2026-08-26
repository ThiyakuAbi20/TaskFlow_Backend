package com.abira.TaskFlow.task.repository;

import com.abira.TaskFlow.task.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {


}
