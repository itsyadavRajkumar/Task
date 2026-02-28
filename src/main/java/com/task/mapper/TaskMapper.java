package com.task.mapper;

import com.task.model.Task;
import com.task.payload.TaskDto;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    public Task mapToEntity(TaskDto taskDto) {
        Task task = new Task();
        task.setSubject(taskDto.getSubject());
        task.setMessage(taskDto.getMessage());
        return task;
    }

    public TaskDto mapToDto(Task task) {
        TaskDto taskDto = new TaskDto();
        taskDto.setId(task.getId());
        taskDto.setSubject(task.getSubject());
        taskDto.setMessage(task.getMessage());
        taskDto.setVersion(task.getVersion());
        return taskDto;
    }

    public void updateEntity(Task task, TaskDto dto) {
        task.setSubject(dto.getSubject());
        task.setMessage(dto.getMessage());
    }
}
