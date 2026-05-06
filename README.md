# Smart Task Management System

A Spring Boot REST API for managing users, projects, tasks, and comments with role-based access control.

## Tech Stack
- Java 17+
- Spring Boot 3.2.0
- Spring Data JPA (Hibernate)
- Spring Security (Basic Authentication)
- MySQL
- Maven

## Setup

### 1. Database
```sql
CREATE DATABASE taskmanagement;
```

Update `src/main/resources/application.properties`:
```properties
spring.datasource.password=YOUR_PASSWORD
```

### 2. Run
```bash
mvn clean install
mvn spring-boot:run
```

Application runs on: `http://localhost:8080`

## Testing

See **API_TESTING_GUIDE.md** for complete testing instructions using Postman.

### Quick Test
1. Import `Task_Management_Postman_Collection.json` into Postman
2. Create ADMIN user: `POST /users`
3. Create USER: `POST /users`
4. Test APIs with Basic Auth

## Features
- ✅ User registration and authentication
- ✅ Role-based access (ADMIN vs USER)
- ✅ Project management
- ✅ Task management with assignment
- ✅ Comment system
- ✅ Dashboard analytics
- ✅ Ownership validation

## Roles

**ADMIN:**
- View all tasks and analytics
- Create/delete projects
- Assign tasks to users
- Cannot assign to themselves

**USER:**
- View own tasks only
- Create tasks (auto-assigned)
- Update own tasks
- Add comments

## Documentation
- **API_TESTING_GUIDE.md** - Complete API testing guide with Postman
- **Task_Management_Postman_Collection.json** - Postman collection

---

**Built with Spring Boot**

```
NEW PROJECT
├─ .idea
│  ├─ compiler.xml
│  ├─ encodings.xml
│  ├─ jarRepositories.xml
│  ├─ material_theme_project_new.xml
│  ├─ misc.xml
│  └─ workspace.xml
├─ API_TESTING_GUIDE.md
├─ pom.xml
├─ README.md
├─ src
│  └─ main
│     ├─ java
│     │  └─ com
│     │     └─ taskmanagement
│     │        ├─ controller
│     │        │  ├─ CommentController.java
│     │        │  ├─ ProjectController.java
│     │        │  ├─ TaskCommentController.java
│     │        │  ├─ TaskController.java
│     │        │  └─ UserController.java
│     │        ├─ entity
│     │        │  ├─ Comment.java
│     │        │  ├─ Project.java
│     │        │  ├─ Task.java
│     │        │  └─ User.java
│     │        ├─ exception
│     │        │  ├─ AccessDeniedException.java
│     │        │  ├─ GlobalExceptionHandler.java
│     │        │  └─ ResourceNotFoundException.java
│     │        ├─ repository
│     │        │  ├─ CommentRepository.java
│     │        │  ├─ ProjectRepository.java
│     │        │  ├─ TaskRepository.java
│     │        │  └─ UserRepository.java
│     │        ├─ security
│     │        │  ├─ CustomUserDetailsService.java
│     │        │  └─ SecurityConfig.java
│     │        ├─ service
│     │        │  ├─ CommentService.java
│     │        │  ├─ ProjectService.java
│     │        │  ├─ TaskService.java
│     │        │  └─ UserService.java
│     │        └─ TaskManagementApplication.java
│     └─ resources
│        └─ application.properties
├─ target
│  ├─ classes
│  │  ├─ application.properties
│  │  └─ com
│  │     └─ taskmanagement
│  │        ├─ controller
│  │        │  ├─ CommentController.class
│  │        │  ├─ ProjectController.class
│  │        │  ├─ TaskCommentController.class
│  │        │  ├─ TaskController.class
│  │        │  └─ UserController.class
│  │        ├─ entity
│  │        │  ├─ Comment.class
│  │        │  ├─ Project.class
│  │        │  ├─ Task$Priority.class
│  │        │  ├─ Task$Status.class
│  │        │  ├─ Task.class
│  │        │  ├─ User$Role.class
│  │        │  └─ User.class
│  │        ├─ exception
│  │        │  ├─ AccessDeniedException.class
│  │        │  ├─ GlobalExceptionHandler.class
│  │        │  └─ ResourceNotFoundException.class
│  │        ├─ repository
│  │        │  ├─ CommentRepository.class
│  │        │  ├─ ProjectRepository.class
│  │        │  ├─ TaskRepository.class
│  │        │  └─ UserRepository.class
│  │        ├─ security
│  │        │  ├─ CustomUserDetailsService.class
│  │        │  └─ SecurityConfig.class
│  │        ├─ service
│  │        │  ├─ CommentService.class
│  │        │  ├─ ProjectService.class
│  │        │  ├─ TaskService.class
│  │        │  └─ UserService.class
│  │        └─ TaskManagementApplication.class
│  └─ generated-sources
│     └─ annotations
└─ Task_Management_Postman_Collection.json

```