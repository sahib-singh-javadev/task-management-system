package com.project2.taskmanager.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project2.taskmanager.Entity.Task;
import com.project2.taskmanager.dto.TaskDTO;
import com.project2.taskmanager.service.TaskService;

import jakarta.validation.Valid;




@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/user/{userId}")
    public Task createTask(@PathVariable Long userId, @Valid @RequestBody TaskDTO taskDTO) {
    	Task task = new Task();
    	task.setTitle(taskDTO.getTitle());
    	task.setStatus(taskDTO.getStatus());

    	return taskService.createTask(userId, task);
    }

    @GetMapping
    
    public Page<Task> getAllTasks(Pageable pageable) {
        return taskService.getAllTasks(pageable);
    }
    

    @GetMapping("/user/{userId}")
    public List<Task> getTasksByUser(@PathVariable Long userId) {
        return taskService.getTasksByUser(userId);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}