package com.project2.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project2.taskmanager.Entity.User;

public interface UserRepository extends JpaRepository<User,Long> {

}
