package com.task.service.impl;

import com.task.exception.ResourceNotFoundException;
import com.task.mapper.TaskMapper;
import com.task.model.Task;
import com.task.payload.TaskDto;
import com.task.repository.TaskRepository;
import com.task.service.TaskService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private static final int MAX_PAGE_SIZE = 50;

    public TaskServiceImpl(TaskRepository taskRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    @Override
    @Transactional
    public TaskDto saveTask(TaskDto taskDto) {
        log.debug("Creating task: subject={}", taskDto.getSubject());
        Task task = taskMapper.mapToEntity(taskDto);
        Task savedTask = taskRepository.save(task);
        log.info("Task Created with id: {}", savedTask.getId());
        return taskMapper.mapToDto(savedTask);
    }

    @Override
    @Transactional(readOnly = true)
    public TaskDto getTaskById(Long id) {

        log.info("Fetching task with id: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", id));

        return taskMapper.mapToDto(task);
    }

    @Override
    @Transactional
    public TaskDto updateTaskById(Long id, TaskDto taskDto) {
        log.info("Updating task with id: {}", id);
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", id));

        taskMapper.updateEntity(task, taskDto);

        return taskMapper.mapToDto(taskRepository.save(task));
    }

    @Override
    @Transactional
    public void deleteTaskById(Long id) {
        log.info("Deleting task with id: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", id));

        taskRepository.delete(task);

        log.info("Task Deleted Successfully with id: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDto> getAllTask(int page, int size) {
        if (page < 0) page = 0;
        if (size <= 0) size = 10;
        if (size > MAX_PAGE_SIZE) size = MAX_PAGE_SIZE;

        log.info("Fetching tasks. page={}, size={}", page, size);

        Page<Task> taskPage = taskRepository.findAll(PageRequest.of(page, size));
        return taskPage.getContent()
                .stream()
                .map(taskMapper::mapToDto)
                .toList();
    }
}
