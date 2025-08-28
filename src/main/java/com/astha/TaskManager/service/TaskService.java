package com.astha.TaskManager.service;

import com.astha.TaskManager.Task;
import com.astha.TaskManager.repositry.TaskRepositry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepositry repository;

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public List<Task> searchTasks(String keyword) {
        return repository.findByTitleContainingIgnoreCase(keyword);
    }

    public Task createTask(Task task) {
        return repository.save(task);
    }

    public Optional<Task> updateTask(Long id, Task newTaskData) {
        return repository.findById(id).map(task -> {
            task.setTitle(newTaskData.getTitle());
            task.setDescription(newTaskData.getDescription());
            task.setCompleted(newTaskData.isCompleted());
            return repository.save(task);
        });
    }

    public Optional<Task> toggleCompleted(Long id) {
        return repository.findById(id).map(task -> {
            task.setCompleted(!task.isCompleted());
            return repository.save(task);
        });
    }

    public void deleteTask(Long id) {
        repository.deleteById(id);
    }

}
