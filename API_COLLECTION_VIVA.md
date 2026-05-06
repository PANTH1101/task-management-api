# Complete API Collection for Viva Presentation
# Smart Task Management System

## 📚 Table of Contents
1. [User Management APIs](#1-user-management-apis)
2. [Project Management APIs](#2-project-management-apis)
3. [Task Management APIs - Basic](#3-task-management-apis---basic)
4. [Task Management APIs - Advanced](#4-task-management-apis---advanced)
5. [Comment Management APIs](#5-comment-management-apis)
6. [Error Codes Reference](#6-error-codes-reference)

---

## Authentication
All APIs (except user registration) require Basic Authentication:
- **Type:** Basic Auth
- **Username:** User's email
- **Password:** User's password

---

# 1. USER MANAGEMENT APIs

## 1.1 Create User (Register)

**Endpoint:** `POST /users`  
**Access:** Public (No authentication required)  
**Description:** Register a new user in the system

### Request Body:
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "user123",
  "role": "USER"
}
```

### Success Response (201 Created):
```json
{
  "id": 2,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "USER",
  "createdAt": "2026-04-03T10:00:00",
  "updatedAt": "2026-04-03T10:00:00"
}
```

**Note:** Password is not returned in response (security)

### Possible Errors:

**400 Bad Request - Duplicate Email:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Email already exists"
}
```

**400 Bad Request - Invalid Email Format:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid email format"
}
```

**400 Bad Request - Missing Required Fields:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Name, email, password, and role are required"
}
```

---

## 1.2 Get All Users

**Endpoint:** `GET /users`  
**Access:** ADMIN only  
**Description:** Retrieve list of all users in the system

### Request:
No request body required

### Success Response (200 OK):
```json
[
  {
    "id": 1,
    "name": "Admin User",
    "email": "admin@example.com",
    "role": "ADMIN",
    "createdAt": "2026-04-01T09:00:00",
    "updatedAt": "2026-04-01T09:00:00"
  },
  {
    "id": 2,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "USER",
    "createdAt": "2026-04-03T10:00:00",
    "updatedAt": "2026-04-03T10:00:00"
  }
]
```

### Possible Errors:

**401 Unauthorized - No Authentication:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**401 Unauthorized - Wrong Password:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Bad credentials"
}
```

**403 Forbidden - USER trying to access:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

---

## 1.3 Get User by ID

**Endpoint:** `GET /users/{id}`  
**Access:** ADMIN only  
**Description:** Retrieve specific user details by ID

### Request:
Path Parameter: `id` (User ID)

### Success Response (200 OK):
```json
{
  "id": 2,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "USER",
  "createdAt": "2026-04-03T10:00:00",
  "updatedAt": "2026-04-03T10:00:00"
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to access:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "User not found with id: 999"
}
```

---

## 1.4 Delete User

**Endpoint:** `DELETE /users/{id}`  
**Access:** ADMIN only  
**Description:** Delete a user from the system

### Request:
Path Parameter: `id` (User ID)

### Success Response (200 OK):
```json
{
  "message": "User deleted successfully"
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to delete:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "User not found with id: 999"
}
```

---

# 2. PROJECT MANAGEMENT APIs

## 2.1 Create Project

**Endpoint:** `POST /projects`  
**Access:** ADMIN only  
**Description:** Create a new project

### Request Body:
```json
{
  "title": "Website Redesign",
  "description": "Complete website overhaul with modern design"
}
```

### Success Response (201 Created):
```json
{
  "id": 1,
  "title": "Website Redesign",
  "description": "Complete website overhaul with modern design",
  "createdAt": "2026-04-03T10:00:00",
  "updatedAt": "2026-04-03T10:00:00"
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to create project:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

**400 Bad Request - Missing title:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Title is required"
}
```

---

## 2.2 Get All Projects

**Endpoint:** `GET /projects`  
**Access:** Authenticated users (ADMIN + USER)  
**Description:** Retrieve list of all projects

### Request:
No request body required

### Success Response (200 OK):
```json
[
  {
    "id": 1,
    "title": "Website Redesign",
    "description": "Complete website overhaul with modern design",
    "createdAt": "2026-04-03T10:00:00",
    "updatedAt": "2026-04-03T10:00:00"
  },
  {
    "id": 2,
    "title": "Mobile App Development",
    "description": "Build iOS and Android apps",
    "createdAt": "2026-04-03T11:00:00",
    "updatedAt": "2026-04-03T11:00:00"
  }
]
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

---

## 2.3 Get Project by ID

**Endpoint:** `GET /projects/{id}`  
**Access:** Authenticated users (ADMIN + USER)  
**Description:** Retrieve specific project details by ID

### Request:
Path Parameter: `id` (Project ID)

### Success Response (200 OK):
```json
{
  "id": 1,
  "title": "Website Redesign",
  "description": "Complete website overhaul with modern design",
  "createdAt": "2026-04-03T10:00:00",
  "updatedAt": "2026-04-03T10:00:00"
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Project not found with id: 999"
}
```

---

## 2.4 Delete Project

**Endpoint:** `DELETE /projects/{id}`  
**Access:** ADMIN only  
**Description:** Delete a project from the system

### Request:
Path Parameter: `id` (Project ID)

### Success Response (200 OK):
```json
{
  "message": "Project deleted successfully"
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to delete:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Project not found with id: 999"
}
```

---

# 3. TASK MANAGEMENT APIs - Basic

## 3.1 Create Task (ADMIN)

**Endpoint:** `POST /tasks`  
**Access:** ADMIN (must assign to other users)  
**Description:** Create a new task and assign to a user

### Request Body:
```json
{
  "title": "Design Homepage",
  "description": "Create mockups for homepage redesign",
  "priority": "HIGH",
  "dueDate": "2026-04-15",
  "assignedTo": {
    "id": 2
  },
  "project": {
    "id": 1
  }
}
```

### Success Response (201 Created):
```json
{
  "id": 1,
  "title": "Design Homepage",
  "description": "Create mockups for homepage redesign",
  "status": "PENDING",
  "priority": "HIGH",
  "dueDate": "2026-04-15",
  "createdAt": "2026-04-03T10:00:00",
  "updatedAt": "2026-04-03T10:00:00",
  "assignedTo": {
    "id": 2,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "USER"
  },
  "project": {
    "id": 1,
    "title": "Website Redesign"
  }
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**400 Bad Request - Admin must assign to user:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "message": "Admin must assign task to a user"
}
```

**400 Bad Request - Admin cannot self-assign:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "message": "Admin cannot assign task to themselves"
}
```

**400 Bad Request - Past due date:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "message": "Due date cannot be in the past"
}
```

**404 Not Found - Invalid user ID:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "User not found with id: 999"
}
```

**404 Not Found - Invalid project ID:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Project not found with id: 999"
}
```

---

## 3.2 Create Task (USER)

**Endpoint:** `POST /tasks`  
**Access:** USER (auto-assigned to self)  
**Description:** Create a new task (automatically assigned to authenticated user)

### Request Body:
```json
{
  "title": "Fix Login Bugs",
  "description": "Resolve login issues",
  "priority": "MEDIUM",
  "dueDate": "2026-04-20",
  "project": {
    "id": 1
  }
}
```

### Success Response (201 Created):
```json
{
  "id": 2,
  "title": "Fix Login Bugs",
  "description": "Resolve login issues",
  "status": "PENDING",
  "priority": "MEDIUM",
  "dueDate": "2026-04-20",
  "createdAt": "2026-04-03T10:00:00",
  "updatedAt": "2026-04-03T10:00:00",
  "assignedTo": {
    "id": 2,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "USER"
  },
  "project": {
    "id": 1,
    "title": "Website Redesign"
  }
}
```

**Note:** Task is automatically assigned to the authenticated user (John)

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**400 Bad Request - Past due date:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "message": "Due date cannot be in the past"
}
```

**404 Not Found - Invalid project ID:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Project not found with id: 999"
}
```

---

## 3.3 Get All Tasks

**Endpoint:** `GET /tasks`  
**Access:** ADMIN only  
**Description:** Retrieve all tasks in the system

### Request:
No request body required

### Success Response (200 OK):
```json
[
  {
    "id": 1,
    "title": "Design Homepage",
    "description": "Create mockups for homepage redesign",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2026-04-15",
    "createdAt": "2026-04-03T10:00:00",
    "updatedAt": "2026-04-03T10:00:00",
    "assignedTo": {
      "id": 2,
      "name": "John Doe",
      "email": "john@example.com",
      "role": "USER"
    },
    "project": {
      "id": 1,
      "title": "Website Redesign"
    }
  },
  {
    "id": 2,
    "title": "Fix Login Bugs",
    "description": "Resolve login issues",
    "status": "IN_PROGRESS",
    "priority": "MEDIUM",
    "dueDate": "2026-04-20",
    "createdAt": "2026-04-03T11:00:00",
    "updatedAt": "2026-04-03T12:00:00",
    "assignedTo": {
      "id": 2,
      "name": "John Doe",
      "email": "john@example.com",
      "role": "USER"
    },
    "project": {
      "id": 1,
      "title": "Website Redesign"
    }
  }
]
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to access:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

---

## 3.4 Get Task by ID

**Endpoint:** `GET /tasks/{id}`  
**Access:** ADMIN (all tasks) + USER (own tasks only)  
**Description:** Retrieve specific task details by ID

### Request:
Path Parameter: `id` (Task ID)

### Success Response (200 OK):
```json
{
  "id": 1,
  "title": "Design Homepage",
  "description": "Create mockups for homepage redesign",
  "status": "PENDING",
  "priority": "HIGH",
  "dueDate": "2026-04-15",
  "createdAt": "2026-04-03T10:00:00",
  "updatedAt": "2026-04-03T10:00:00",
  "assignedTo": {
    "id": 2,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "USER"
  },
  "project": {
    "id": 1,
    "title": "Website Redesign"
  }
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER accessing other's task:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "message": "You do not have permission to access this task"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Task not found with id: 999"
}
```

---

## 3.5 Update Task

**Endpoint:** `PUT /tasks/{id}`  
**Access:** ADMIN (all tasks) + USER (own tasks only)  
**Description:** Update task details

### Request:
Path Parameter: `id` (Task ID)

### Request Body:
```json
{
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "dueDate": "2026-04-25"
}
```

**Note:** You can update any combination of: title, description, status, priority, dueDate

### Success Response (200 OK):
```json
{
  "id": 1,
  "title": "Design Homepage",
  "description": "Create mockups for homepage redesign",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "dueDate": "2026-04-25",
  "createdAt": "2026-04-03T10:00:00",
  "updatedAt": "2026-04-03T14:30:00",
  "assignedTo": {
    "id": 2,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "USER"
  },
  "project": {
    "id": 1,
    "title": "Website Redesign"
  }
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER updating other's task:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "message": "You do not have permission to access this task"
}
```

**400 Bad Request - Past due date for incomplete task:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "message": "Cannot set past due date for incomplete tasks"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Task not found with id: 999"
}
```

---

## 3.6 Delete Task

**Endpoint:** `DELETE /tasks/{id}`  
**Access:** ADMIN only  
**Description:** Delete a task from the system

### Request:
Path Parameter: `id` (Task ID)

### Success Response (200 OK):
```json
{
  "message": "Task deleted successfully"
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to delete:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Task not found with id: 999"
}
```

---

# 4. TASK MANAGEMENT APIs - Advanced

## 4.1 Get My Tasks

**Endpoint:** `GET /tasks/my`  
**Access:** Authenticated users (ADMIN sees all, USER sees own)  
**Description:** Get tasks for authenticated user

### Request:
No request body required

### Success Response (200 OK) - USER:
```json
[
  {
    "id": 1,
    "title": "Design Homepage",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2026-04-15",
    "assignedTo": {
      "id": 2,
      "name": "John Doe",
      "email": "john@example.com"
    }
  }
]
```

### Success Response (200 OK) - ADMIN:
```json
[
  {
    "id": 1,
    "title": "Design Homepage",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2026-04-15",
    "assignedTo": {
      "id": 2,
      "name": "John Doe"
    }
  },
  {
    "id": 2,
    "title": "Backend API",
    "status": "IN_PROGRESS",
    "priority": "MEDIUM",
    "dueDate": "2026-04-18",
    "assignedTo": {
      "id": 3,
      "name": "Jane Smith"
    }
  }
]
```

**Note:** ADMIN sees all tasks, USER sees only their assigned tasks

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

---

## 4.2 Get My Tasks by Status

**Endpoint:** `GET /tasks/my/status/{status}`  
**Access:** Authenticated users (ADMIN sees all, USER sees own)  
**Description:** Filter tasks by status

### Request:
Path Parameter: `status` (PENDING, IN_PROGRESS, DONE)

### Example: `GET /tasks/my/status/PENDING`

### Success Response (200 OK):
```json
[
  {
    "id": 1,
    "title": "Design Homepage",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2026-04-15",
    "assignedTo": {
      "id": 2,
      "name": "John Doe"
    }
  }
]
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**400 Bad Request - Invalid status:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid status value. Must be PENDING, IN_PROGRESS, or DONE"
}
```

---

## 4.3 Get My Tasks by Priority

**Endpoint:** `GET /tasks/my/priority/{priority}`  
**Access:** Authenticated users (ADMIN sees all, USER sees own)  
**Description:** Filter tasks by priority

### Request:
Path Parameter: `priority` (LOW, MEDIUM, HIGH)

### Example: `GET /tasks/my/priority/HIGH`

### Success Response (200 OK):
```json
[
  {
    "id": 1,
    "title": "Design Homepage",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2026-04-15",
    "assignedTo": {
      "id": 2,
      "name": "John Doe"
    }
  }
]
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**400 Bad Request - Invalid priority:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid priority value. Must be LOW, MEDIUM, or HIGH"
}
```

---

## 4.4 Get Tasks by User ID

**Endpoint:** `GET /tasks/user/{userId}`  
**Access:** ADMIN only  
**Description:** Get all tasks assigned to a specific user

### Request:
Path Parameter: `userId` (User ID)

### Example: `GET /tasks/user/2`

### Success Response (200 OK):
```json
[
  {
    "id": 1,
    "title": "Design Homepage",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2026-04-15",
    "assignedTo": {
      "id": 2,
      "name": "John Doe",
      "email": "john@example.com"
    }
  },
  {
    "id": 2,
    "title": "Fix Login Bugs",
    "status": "IN_PROGRESS",
    "priority": "MEDIUM",
    "dueDate": "2026-04-20",
    "assignedTo": {
      "id": 2,
      "name": "John Doe",
      "email": "john@example.com"
    }
  }
]
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to access:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "User not found with id: 999"
}
```

---

## 4.5 Get Tasks by Project

**Endpoint:** `GET /tasks/project/{projectId}`  
**Access:** Authenticated users (ADMIN + USER)  
**Description:** Get all tasks for a specific project

### Request:
Path Parameter: `projectId` (Project ID)

### Example: `GET /tasks/project/1`

### Success Response (200 OK):
```json
[
  {
    "id": 1,
    "title": "Design Homepage",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2026-04-15",
    "project": {
      "id": 1,
      "title": "Website Redesign"
    }
  },
  {
    "id": 2,
    "title": "Fix Login Bugs",
    "status": "IN_PROGRESS",
    "priority": "MEDIUM",
    "dueDate": "2026-04-20",
    "project": {
      "id": 1,
      "title": "Website Redesign"
    }
  }
]
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Project not found with id: 999"
}
```

---

## 4.6 Get Tasks by Status (All)

**Endpoint:** `GET /tasks/status/{status}`  
**Access:** ADMIN only  
**Description:** Get all tasks with specific status

### Request:
Path Parameter: `status` (PENDING, IN_PROGRESS, DONE)

### Example: `GET /tasks/status/PENDING`

### Success Response (200 OK):
```json
[
  {
    "id": 1,
    "title": "Design Homepage",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2026-04-15",
    "assignedTo": {
      "id": 2,
      "name": "John Doe"
    }
  },
  {
    "id": 3,
    "title": "Database Migration",
    "status": "PENDING",
    "priority": "LOW",
    "dueDate": "2026-04-22",
    "assignedTo": {
      "id": 3,
      "name": "Jane Smith"
    }
  }
]
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to access:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

---

## 4.7 Get Tasks by Priority (All)

**Endpoint:** `GET /tasks/priority/{priority}`  
**Access:** ADMIN only  
**Description:** Get all tasks with specific priority

### Request:
Path Parameter: `priority` (LOW, MEDIUM, HIGH)

### Example: `GET /tasks/priority/HIGH`

### Success Response (200 OK):
```json
[
  {
    "id": 1,
    "title": "Design Homepage",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2026-04-15"
  },
  {
    "id": 4,
    "title": "Security Audit",
    "status": "IN_PROGRESS",
    "priority": "HIGH",
    "dueDate": "2026-04-18"
  }
]
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to access:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

---

## 4.8 Search Tasks

**Endpoint:** `GET /tasks/search?keyword={keyword}`  
**Access:** ADMIN only  
**Description:** Search tasks by keyword in title

### Request:
Query Parameter: `keyword` (Search term)

### Example: `GET /tasks/search?keyword=design`

### Success Response (200 OK):
```json
[
  {
    "id": 1,
    "title": "Design Homepage",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2026-04-15"
  },
  {
    "id": 5,
    "title": "Design Database Schema",
    "status": "DONE",
    "priority": "MEDIUM",
    "dueDate": "2026-04-10"
  }
]
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to access:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

---

## 4.9 Get Overdue Tasks

**Endpoint:** `GET /tasks/overdue`  
**Access:** ADMIN only  
**Description:** Get all tasks that are overdue (due date < today and status != DONE)

### Request:
No request body required

### Success Response (200 OK):
```json
[
  {
    "id": 6,
    "title": "Update Documentation",
    "status": "PENDING",
    "priority": "LOW",
    "dueDate": "2026-03-28",
    "assignedTo": {
      "id": 2,
      "name": "John Doe"
    }
  },
  {
    "id": 7,
    "title": "Code Review",
    "status": "IN_PROGRESS",
    "priority": "MEDIUM",
    "dueDate": "2026-04-01",
    "assignedTo": {
      "id": 3,
      "name": "Jane Smith"
    }
  }
]
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to access:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

---

## 4.10 Get Dashboard

**Endpoint:** `GET /tasks/dashboard`  
**Access:** ADMIN only  
**Description:** Get task statistics and analytics

### Request:
No request body required

### Success Response (200 OK):
```json
{
  "totalTasks": 15,
  "pendingTasks": 5,
  "inProgressTasks": 7,
  "completedTasks": 3,
  "overdueTasks": 2
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to access:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

---

## 4.11 Assign Task to User

**Endpoint:** `PUT /tasks/{taskId}/assign/{userId}`  
**Access:** ADMIN only  
**Description:** Reassign a task to a different user

### Request:
Path Parameters:
- `taskId` (Task ID)
- `userId` (User ID to assign to)

### Example: `PUT /tasks/1/assign/3`

### Success Response (200 OK):
```json
{
  "id": 1,
  "title": "Design Homepage",
  "status": "PENDING",
  "priority": "HIGH",
  "dueDate": "2026-04-15",
  "assignedTo": {
    "id": 3,
    "name": "Jane Smith",
    "email": "jane@example.com",
    "role": "USER"
  }
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to assign:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

**404 Not Found - Invalid task ID:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Task not found with id: 999"
}
```

**404 Not Found - Invalid user ID:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "User not found with id: 999"
}
```

---

## 4.12 Delete Tasks by Project

**Endpoint:** `DELETE /tasks/project/{projectId}`  
**Access:** ADMIN only  
**Description:** Delete all tasks associated with a project

### Request:
Path Parameter: `projectId` (Project ID)

### Example: `DELETE /tasks/project/1`

### Success Response (200 OK):
```json
{
  "message": "All tasks for project deleted successfully"
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER trying to delete:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Project not found with id: 999"
}
```

---

## 4.13 Get Task with Comments

**Endpoint:** `GET /tasks/{id}/details`  
**Access:** ADMIN (all tasks) + USER (own tasks only)  
**Description:** Get task details with all associated comments

### Request:
Path Parameter: `id` (Task ID)

### Example: `GET /tasks/1/details`

### Success Response (200 OK):
```json
{
  "id": 1,
  "title": "Design Homepage",
  "description": "Create mockups for homepage redesign",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "dueDate": "2026-04-15",
  "createdAt": "2026-04-03T10:00:00",
  "updatedAt": "2026-04-03T14:00:00",
  "assignedTo": {
    "id": 2,
    "name": "John Doe",
    "email": "john@example.com"
  },
  "project": {
    "id": 1,
    "title": "Website Redesign"
  },
  "comments": [
    {
      "id": 1,
      "content": "Started working on this task",
      "createdAt": "2026-04-03T11:00:00",
      "user": {
        "id": 2,
        "name": "John Doe"
      }
    },
    {
      "id": 2,
      "content": "Making good progress",
      "createdAt": "2026-04-03T14:00:00",
      "user": {
        "id": 2,
        "name": "John Doe"
      }
    }
  ]
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER accessing other's task:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "message": "You do not have permission to access this task"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Task not found with id: 999"
}
```

---

# 5. COMMENT MANAGEMENT APIs

## 5.1 Add Comment

**Endpoint:** `POST /comments`  
**Access:** Authenticated users (can only comment on own tasks)  
**Description:** Add a comment to a task

### Request Body:
```json
{
  "content": "Started working on this task",
  "task": {
    "id": 1
  }
}
```

**Note:** User is automatically taken from authenticated session

### Success Response (201 Created):
```json
{
  "id": 1,
  "content": "Started working on this task",
  "createdAt": "2026-04-03T11:00:00",
  "user": {
    "id": 2,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "USER"
  },
  "task": {
    "id": 1,
    "title": "Design Homepage"
  }
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER commenting on other's task:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "message": "You do not have permission to access this task"
}
```

**404 Not Found - Invalid task ID:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Task not found with id: 999"
}
```

**400 Bad Request - Empty content:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Content is required"
}
```

---

## 5.2 Get Comments by Task

**Endpoint:** `GET /comments/task/{taskId}`  
**Access:** ADMIN (all tasks) + USER (own tasks only)  
**Description:** Get all comments for a specific task

### Request:
Path Parameter: `taskId` (Task ID)

### Example: `GET /comments/task/1`

### Success Response (200 OK):
```json
[
  {
    "id": 1,
    "content": "Started working on this task",
    "createdAt": "2026-04-03T11:00:00",
    "user": {
      "id": 2,
      "name": "John Doe",
      "email": "john@example.com"
    },
    "task": {
      "id": 1,
      "title": "Design Homepage"
    }
  },
  {
    "id": 2,
    "content": "Making good progress",
    "createdAt": "2026-04-03T14:00:00",
    "user": {
      "id": 2,
      "name": "John Doe",
      "email": "john@example.com"
    },
    "task": {
      "id": 1,
      "title": "Design Homepage"
    }
  }
]
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER accessing comments on other's task:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "message": "You do not have permission to access this task"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Task not found with id: 999"
}
```

---

## 5.3 Add Comment (Alternative Endpoint)

**Endpoint:** `POST /tasks/{taskId}/comments`  
**Access:** Authenticated users (can only comment on own tasks)  
**Description:** Add a comment to a task using task ID in URL

### Request:
Path Parameter: `taskId` (Task ID)

### Request Body:
```json
{
  "content": "Great progress on this!",
  "task": {
    "id": 1
  }
}
```

**Note:** User is automatically taken from authenticated session. Task ID in URL overrides task ID in body.

### Success Response (201 Created):
```json
{
  "id": 3,
  "content": "Great progress on this!",
  "createdAt": "2026-04-03T15:00:00",
  "user": {
    "id": 2,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "USER"
  },
  "task": {
    "id": 1,
    "title": "Design Homepage"
  }
}
```

### Possible Errors:

**401 Unauthorized:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

**403 Forbidden - USER commenting on other's task:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 403,
  "message": "You do not have permission to access this task"
}
```

**404 Not Found:**
```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 404,
  "message": "Task not found with id: 999"
}
```

---

# 6. ERROR CODES REFERENCE

## HTTP Status Codes Used

### 200 OK
- **Description:** Request successful
- **Used in:** GET, PUT, DELETE operations
- **Example:** Successfully retrieved tasks, updated task, deleted resource

### 201 Created
- **Description:** Resource created successfully
- **Used in:** POST operations
- **Example:** User registered, task created, comment added

### 400 Bad Request
- **Description:** Invalid request data or business rule violation
- **Common Causes:**
  - Missing required fields
  - Invalid data format
  - Business rule violations (e.g., past due date, admin self-assignment)
  - Invalid enum values (status, priority, role)
- **Examples:**
  - "Due date cannot be in the past"
  - "Admin must assign task to a user"
  - "Admin cannot assign task to themselves"
  - "Cannot set past due date for incomplete tasks"
  - "Email already exists"
  - "Content is required"

### 401 Unauthorized
- **Description:** Authentication required or failed
- **Common Causes:**
  - No authentication credentials provided
  - Wrong email or password
  - Invalid or expired credentials
- **Examples:**
  - "Full authentication is required to access this resource"
  - "Bad credentials"

### 403 Forbidden
- **Description:** Authenticated but not authorized to access resource
- **Common Causes:**
  - USER trying to access ADMIN-only endpoints
  - USER trying to access another user's tasks
  - USER trying to view/comment on tasks not assigned to them
  - Insufficient permissions for the operation
- **Examples:**
  - "Access Denied"
  - "You do not have permission to access this task"

### 404 Not Found
- **Description:** Requested resource does not exist
- **Common Causes:**
  - Invalid ID in URL path
  - Resource deleted or never existed
  - Typo in resource ID
- **Examples:**
  - "Task not found with id: 999"
  - "User not found with id: 999"
  - "Project not found with id: 999"

---

## Error Response Format

All errors follow this consistent format:

```json
{
  "timestamp": "2026-04-03T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Detailed error message explaining what went wrong"
}
```

**Fields:**
- `timestamp`: When the error occurred (ISO 8601 format)
- `status`: HTTP status code (400, 401, 403, 404)
- `error`: HTTP status text
- `message`: Detailed explanation of the error

---

## Common Error Scenarios by Feature

### Authentication Errors
| Scenario | Status | Message |
|----------|--------|---------|
| No credentials | 401 | Full authentication is required |
| Wrong password | 401 | Bad credentials |
| Wrong email | 401 | Bad credentials |

### Authorization Errors
| Scenario | Status | Message |
|----------|--------|---------|
| USER accessing admin API | 403 | Access Denied |
| USER accessing other's task | 403 | You do not have permission to access this task |
| USER trying to delete | 403 | Access Denied |

### Task Creation Errors
| Scenario | Status | Message |
|----------|--------|---------|
| Past due date | 400 | Due date cannot be in the past |
| Admin no assignedTo | 400 | Admin must assign task to a user |
| Admin self-assign | 400 | Admin cannot assign task to themselves |
| Invalid user ID | 404 | User not found with id: X |
| Invalid project ID | 404 | Project not found with id: X |

### Task Update Errors
| Scenario | Status | Message |
|----------|--------|---------|
| Past date for incomplete task | 400 | Cannot set past due date for incomplete tasks |
| USER updating other's task | 403 | You do not have permission to access this task |
| Invalid task ID | 404 | Task not found with id: X |

### Comment Errors
| Scenario | Status | Message |
|----------|--------|---------|
| Empty content | 400 | Content is required |
| USER commenting on other's task | 403 | You do not have permission to access this task |
| Invalid task ID | 404 | Task not found with id: X |

### Resource Not Found Errors
| Scenario | Status | Message |
|----------|--------|---------|
| Task doesn't exist | 404 | Task not found with id: X |
| User doesn't exist | 404 | User not found with id: X |
| Project doesn't exist | 404 | Project not found with id: X |

---

## Testing Error Scenarios in Postman

### Test 401 Unauthorized
1. Remove authentication from request
2. Send request
3. Expected: 401 Unauthorized

### Test 403 Forbidden
1. Login as USER (john@example.com)
2. Try to access `GET /tasks` (admin only)
3. Expected: 403 Forbidden

### Test 404 Not Found
1. Use invalid ID: `GET /tasks/99999`
2. Expected: 404 Not Found

### Test 400 Bad Request
1. Create task with past due date
2. Expected: 400 Bad Request

---

## 🎯 Summary

**Total APIs:** 28 endpoints

**By Category:**
- User Management: 4 APIs
- Project Management: 4 APIs
- Task Management (Basic): 6 APIs
- Task Management (Advanced): 13 APIs
- Comment Management: 3 APIs

**Error Codes:**
- 200 OK - Success
- 201 Created - Resource created
- 400 Bad Request - Invalid data/business rules
- 401 Unauthorized - Authentication failed
- 403 Forbidden - Insufficient permissions
- 404 Not Found - Resource doesn't exist

**Authentication:** Basic Auth (email + password)

**Roles:** ADMIN (full access) + USER (restricted access)

---

**End of API Collection Document**
