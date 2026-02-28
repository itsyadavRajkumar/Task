package com.task.controller;

import com.task.payload.TaskDto;
import com.task.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    //    http://localhost:8080/app/create
    @PostMapping("/create")
    public TaskDto saveTask(@RequestBody TaskDto taskDto) {
        return taskService.saveTask(taskDto);
    }

    //    http://localhost:8080/app/find/1
    @GetMapping("/find/{id}")
    public ResponseEntity<TaskDto> getTask(@PathVariable Long id) {
        TaskDto taskDto = taskService.getTaskById(id);
        return ResponseEntity.ok(taskDto);
    }

    //    http://localhost:8080/app/update/1
    @PutMapping("/update/{id}")
    public TaskDto updateTask(@PathVariable Long id,
                              @RequestBody TaskDto taskDto) {
        return taskService.updateTaskById(id, taskDto);
    }

    //    http://localhost:8080/app/delete/2
    @DeleteMapping("/delete/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTaskById(id);
    }

    //    http://localhost:8080/app/all?page=0&size=10
    @GetMapping("/all")
    public List<TaskDto> getAllTask(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size) {
        return taskService.getAllTask(page, size);
    }
}
