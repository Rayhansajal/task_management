package com.example.task_management.sevice;

import com.example.task_management.dto.TaskDTO;
import com.example.task_management.dto.TaskRequest;

import java.util.List;

public interface TaskService {
    TaskDTO createTask(TaskRequest request);
    TaskDTO getTaskById(Long id);
    List<TaskDTO> getAllTasks();
    TaskDTO updateTask(Long id, TaskRequest request);
    void deleteTask(Long id);
    TaskDTO toggleComplete(Long id);
}
