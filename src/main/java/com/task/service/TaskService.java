package com.task.service;

import com.task.payload.TaskDto;

import java.util.List;

public interface TaskService {
    TaskDto saveTask(TaskDto taskDto);

    TaskDto getTaskById(Long id);

    TaskDto updateTaskById(Long id, TaskDto taskDto);

    void deleteTaskById(Long id);

    List<TaskDto> getAllTask(int page, int size);
}
