# Task Management System

A **Spring Boot REST API** for managing users and their tasks.
This project demonstrates a layered backend architecture using **Spring Boot, Spring Data JPA, MySQL, Pagination, and Swagger API documentation**.

---

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* REST APIs
* Swagger (OpenAPI)
* Postman
* Maven

---

## Features

* Create Users
* Get All Users
* Get User by ID
* Delete User
* Create Tasks for a User
* Get All Tasks (with Pagination & Sorting)
* Get Tasks by User
* Delete Task
* Input Validation using DTO
* Global Exception Handling
* Swagger API Documentation

---

## Project Architecture

The project follows a **layered architecture**:

Controller → Service → Repository → Entity → Database

### Package Structure

```
src/main/java/com/project2/taskmanager

controller   → REST API endpoints
service      → business logic
repository   → database operations (Spring Data JPA)
entity       → JPA entities
dto          → data transfer objects
exception    → global exception handling
```

---

## API Endpoints

### User APIs

| Method | Endpoint      | Description     |
| ------ | ------------- | --------------- |
| GET    | `/users`      | Get all users   |
| GET    | `/users/{id}` | Get user by ID  |
| POST   | `/users`      | Create new user |
| DELETE | `/users/{id}` | Delete user     |

---

### Task APIs

| Method | Endpoint               | Description                          |
| ------ | ---------------------- | ------------------------------------ |
| GET    | `/tasks`               | Get all tasks (pagination & sorting) |
| GET    | `/tasks/user/{userId}` | Get tasks for a user                 |
| POST   | `/tasks/user/{userId}` | Create task for user                 |
| DELETE | `/tasks/{id}`          | Delete task                          |

---

## Pagination Example

```
GET /tasks?page=0&size=5&sort=id,desc
```

Parameters:

* **page** → page number
* **size** → number of records per page
* **sort** → field for sorting

---

## API Documentation (Swagger)

After running the application, open Swagger UI:

```
http://localhost:8080/swagger-ui/index.html
```

Swagger provides interactive API documentation where you can test endpoints directly from the browser.

---

## How to Run the Project

### 1. Clone the repository

```
git clone https://github.com/your-username/task-management-system.git
```

### 2. Navigate to project folder

```
cd task-management-system
```

### 3. Create MySQL database

```
CREATE DATABASE taskdb;
```

### 4. Configure database in `application.properties`

```
spring.datasource.url=jdbc:mysql://localhost:3306/taskdb
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 5. Run the Spring Boot application

Run:

```
TaskmanagerApplication.java
```

---

## Testing APIs

You can test APIs using:

* Swagger UI
* Postman
* Browser

Example:

```
http://localhost:8080/tasks
```

---

## Future Improvements

* Task status filtering
* Task update API
* Authentication using Spring Security + JWT
* Unit and integration testing
* Docker deployment

---

## Author

**Sahibdeep Singh**

GitHub:
https://github.com/sahib-singh-javadev
