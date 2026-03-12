package com.project2.taskmanager.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project2.taskmanager.Entity.Task;


public interface TaskRepository extends JpaRepository<Task, Long> {
List<Task>findByUserId(Long userId);
Page<Task> findAll(Pageable pageable);
}
