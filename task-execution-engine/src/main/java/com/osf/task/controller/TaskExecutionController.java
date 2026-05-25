package com.osf.task.controller;

import com.osf.task.model.TaskItem;
import com.osf.task.service.TaskExecutionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskExecutionController {

    private final TaskExecutionService service;

    public TaskExecutionController(TaskExecutionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TaskItem> create(@Valid @RequestBody TaskItem task) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createTask(task));
    }
}
