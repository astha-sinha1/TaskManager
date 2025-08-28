package com.astha.TaskManager.controller;

import com.astha.TaskManager.Task;
import com.astha.TaskManager.repositry.TaskRepositry;
import com.astha.TaskManager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class TaskController {

    @Autowired
    private TaskService service;

    @GetMapping("/tasks")
    public List<Task> getTasks(@RequestParam(required = false) String search) {
        return search != null ? service.searchTasks(search) : service.getAllTasks();
    }

    @PostMapping("/tasks")
    public Task addTask(@RequestBody Task task) {
        return service.createTask(task);
    }

    @PutMapping("/tasks/{id}")
    public Optional<Task> updateTask(@PathVariable Long id, @RequestBody Task task) {
        return service.updateTask(id, task);
    }

    @PutMapping("/tasks/{id}/toggle")
    public Optional<Task> toggleTask(@PathVariable Long id) {
        return service.toggleCompleted(id);
    }

    @DeleteMapping("/tasks/{id}")
    public void deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
    }

}
