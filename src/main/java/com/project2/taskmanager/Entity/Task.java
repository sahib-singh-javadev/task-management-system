package com.project2.taskmanager.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Task {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private long id;
private String title;
private String status;

@ManyToOne
@JoinColumn(name="user_id")
private User user;

public Task() {
}

public long getId() {
	return id;
}




public String getTitle() {
	return title;
}

public void setTitle(String title) {
	this.title = title;
}

public String getStatus() {
	return status;
}

public void setStatus(String status) {
	this.status = status;
}

public User getUser() {
	return user;
}

public void setUser(User user) {
	this.user = user;
}

}

