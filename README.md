# TodoWebApp 📝

A full-stack **Todo Web Application** built using **Spring Boot** that allows users to efficiently manage their daily tasks. The application provides a clean and intuitive interface for creating, updating, deleting, and tracking tasks through a RESTful backend.

## 🚀 Features

* Create new tasks
* View all tasks
* Update existing tasks
* Delete tasks
* Mark tasks as completed
* RESTful API architecture
* Persistent data storage using MySQL
* Clean and maintainable codebase

## 🛠️ Tech Stack

### Backend

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Hibernate

### Database

* MySQL

### Build Tool

* Maven

## 📌 REST API Endpoints

| Method | Endpoint      | Description             |
| ------ | ------------- | ----------------------- |
| GET    | `/tasks`      | Retrieve all tasks      |
| GET    | `/tasks/{id}` | Retrieve a task by ID   |
| POST   | `/tasks`      | Create a new task       |
| PUT    | `/tasks/{id}` | Update an existing task |
| DELETE | `/tasks/{id}` | Delete a task           |

## ⚙️ Getting Started

### Prerequisites

* Java 17 or later
* Maven
* MySQL

### Clone the Repository

```bash
git clone https://github.com/aakash04-c/TodoWebApp.git
```

### Navigate to the Project

```bash
cd TodoWebApp
```

### Configure the Database

Update the `src/main/resources/application.properties` file with your MySQL credentials.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## 📂 Project Highlights

* RESTful API Development
* CRUD Operations
* Layered Architecture
* Dependency Injection
* Spring Data JPA Integration
* Database Persistence
* Clean Code Practices

## 📈 Future Improvements

* User Authentication (Spring Security & JWT)
* User Registration & Login
* Task Categories
* Due Dates & Reminders
* Search and Filter Tasks
* Pagination & Sorting
* Docker Support
* Cloud Deployment

## 🤝 Contributing

Contributions are welcome! Feel free to fork the repository, create a feature branch, and submit a pull request.

## 📄 License

This project is intended for learning, educational purposes, and portfolio demonstration.

---

⭐ If you found this project useful, consider giving it a star on GitHub!
