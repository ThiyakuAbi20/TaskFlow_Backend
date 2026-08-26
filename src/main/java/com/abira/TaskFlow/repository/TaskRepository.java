package com.abira.TaskFlow.repository;

import com.abira.TaskFlow.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {


}
