package com.project2.taskmanager.service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project2.taskmanager.Entity.Task;
import com.project2.taskmanager.Entity.User;
import com.project2.taskmanager.repository.TaskRepository;
import com.project2.taskmanager.repository.UserRepository;



@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    public Task createTask(Long userId, Task task) {

        User user = userRepository.findById(userId).orElse(null);

        if (user != null) {
            task.setUser(user);
            return taskRepository.save(task);
        }

        return null;
    }

    public Page<Task> getAllTasks(Pageable pageable) {
        return taskRepository.findAll(pageable);
    }
    

    public List<Task> getTasksByUser(Long userId) {
        return taskRepository.findByUserId(userId);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}