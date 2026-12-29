package com.shaiksohael.taskvault.controller;

import com.shaiksohael.taskvault.exception.TaskNotFoundException;
import com.shaiksohael.taskvault.model.TaskItem;
import com.shaiksohael.taskvault.repository.TaskItemRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskItemRepository repository;

    public TaskController(TaskItemRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<TaskItem> list(
            @RequestParam(required = false) Boolean completed,
            @RequestParam(required = false) TaskItem.Priority priority) {
        if (completed != null) {
            return repository.findByCompleted(completed);
        }
        if (priority != null) {
            return repository.findByPriority(priority);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public TaskItem get(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    @PostMapping
    public ResponseEntity<TaskItem> create(@Valid @RequestBody TaskItem task) {
        task.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(task));
    }

    @PutMapping("/{id}")
    public TaskItem replace(@PathVariable Long id, @Valid @RequestBody TaskItem update) {
        TaskItem task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        task.setTitle(update.getTitle());
        task.setDescription(update.getDescription());
        task.setPriority(update.getPriority());
        task.setDueDate(update.getDueDate());
        task.setCompleted(update.isCompleted());
        return repository.save(task);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        TaskItem task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        repository.delete(task);
        return ResponseEntity.noContent().build();
    }
}
