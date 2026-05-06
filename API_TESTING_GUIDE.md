# API Testing Guide - Smart Task Management System

## 🎯 Overview
This guide shows you how to test all APIs using Postman.

---

## 🔧 Postman Setup

### 1. Import Collection
- Open Postman
- Click **Import**
- Select `Task_Management_Postman_Collection.json`
- All requests will be loaded

### 2. Set Authentication
For each request (except user registration):
- Go to **Authorization** tab
- Select **Basic Auth**
- Username: `admin@example.com`
- Password: `admin123`

---

## 👤 Step 1: Create Users

### Create Admin User
**Endpoint:** `POST /users`  
**Auth:** None (public)

**Body:**
```json
{
  "name": "Admin User",
  "email": "admin@example.com",
  "password": "admin123",
  "role": "ADMIN"
}
```

**Expected:** 201 Created

---

### Create Regular User
**Endpoint:** `POST /users`  
**Auth:** None (public)

**Body:**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "user123",
  "role": "USER"
}
```

**Expected:** 201 Created

---

## 📁 Step 2: Create Project (ADMIN Only)

**Endpoint:** `POST /projects`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Body:**
```json
{
  "title": "Website Redesign",
  "description": "Complete website overhaul"
}
```

**Expected:** 201 Created

**Note:** Save the project `id` from response (usually 1)

---

## ✅ Step 3: Create Tasks

### As ADMIN (Assign to User)
**Endpoint:** `POST /tasks`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Body:**
```json
{
  "title": "Design Homepage",
  "description": "Create mockups for homepage",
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

**Expected:** 201 Created  
**Note:** Task is assigned to user with ID 2 (John)

**Rules for ADMIN:**
- ✅ Must provide `assignedTo`
- ❌ Cannot assign to themselves
- ❌ Cannot leave unassigned
- ✅ Due date must be today or future

**Validation Errors:**
- Past due date → 400 Bad Request: "Due date cannot be in the past"
- No assignedTo → 400 Bad Request: "Admin must assign task to a user"
- Self-assignment → 400 Bad Request: "Admin cannot assign task to themselves"

---

### As USER (Auto-Assigned)
**Endpoint:** `POST /tasks`  
**Auth:** Basic Auth (john@example.com / user123)

**Body:**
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

**Expected:** 201 Created  
**Note:** Task is automatically assigned to John (authenticated user)

**Rules for USER:**
- ✅ Task auto-assigned to self
- ❌ Cannot assign to others
- ✅ Due date must be today or future

**Validation Errors:**
- Past due date → 400 Bad Request: "Due date cannot be in the past"

---

## 📊 Step 4: View Tasks

### ADMIN - View All Tasks
**Endpoint:** `GET /tasks`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Expected:** 200 OK with all tasks

---

### USER - View My Tasks
**Endpoint:** `GET /tasks/my`  
**Auth:** Basic Auth (john@example.com / user123)

**Expected:** 200 OK with only John's tasks

**Note:** ADMIN sees all tasks, USER sees only own tasks

---

### Filter My Tasks by Status
**Endpoint:** `GET /tasks/my/status/PENDING`  
**Auth:** Basic Auth (john@example.com / user123)

**Expected:** 200 OK with John's pending tasks

**Other statuses:** `IN_PROGRESS`, `DONE`

---

### Filter My Tasks by Priority
**Endpoint:** `GET /tasks/my/priority/HIGH`  
**Auth:** Basic Auth (john@example.com / user123)

**Expected:** 200 OK with John's high priority tasks

**Other priorities:** `LOW`, `MEDIUM`

---

### View Specific Task
**Endpoint:** `GET /tasks/1`  
**Auth:** Basic Auth (john@example.com / user123)

**Expected:** 
- 200 OK if task belongs to John
- 403 Forbidden if task belongs to someone else

---

## 🔄 Step 5: Update Task

**Endpoint:** `PUT /tasks/1`  
**Auth:** Basic Auth (john@example.com / user123)

**Body:**
```json
{
  "status": "IN_PROGRESS"
}
```

**Expected:** 200 OK with updated task

**You can update:**
- `title`
- `description`
- `status`
- `priority`
- `dueDate` (must be today or future for incomplete tasks)

**Due Date Validation:**
- ✅ Can set future date for any task
- ✅ Can set past date only if status = DONE
- ❌ Cannot set past date for PENDING or IN_PROGRESS tasks

**Example - Update Due Date:**
```json
{
  "dueDate": "2026-04-25"
}
```

**Error Example:**
```json
{
  "status": "IN_PROGRESS",
  "dueDate": "2026-03-01"
}
```
**Expected:** 400 Bad Request: "Cannot set past due date for incomplete tasks"

---

## 💬 Step 6: Add Comments

### Add Comment to Task
**Endpoint:** `POST /comments`  
**Auth:** Basic Auth (john@example.com / user123)

**Body:**
```json
{
  "content": "Started working on this task",
  "task": {
    "id": 1
  }
}
```

**Expected:** 201 Created

**Note:** User is automatically taken from authenticated session. USER can only comment on own tasks.

---

### View Comments on Task
**Endpoint:** `GET /comments/task/1`  
**Auth:** Basic Auth (john@example.com / user123)

**Expected:** 
- 200 OK if task belongs to John
- 403 Forbidden if task belongs to someone else

---

### Alternative: Add Comment
**Endpoint:** `POST /tasks/1/comments`  
**Auth:** Basic Auth (john@example.com / user123)

**Body:**
```json
{
  "content": "Making good progress",
  "task": {
    "id": 1
  }
}
```

**Expected:** 201 Created

**Note:** User is automatically taken from authenticated session

---

## 🔐 Step 7: Admin-Only APIs

### View Dashboard
**Endpoint:** `GET /tasks/dashboard`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Expected:** 200 OK

**Response:**
```json
{
  "totalTasks": 10,
  "pendingTasks": 3,
  "inProgressTasks": 5,
  "completedTasks": 2,
  "overdueTasks": 1
}
```

---

### View Overdue Tasks
**Endpoint:** `GET /tasks/overdue`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Expected:** 200 OK with overdue tasks

---

### View Tasks by User
**Endpoint:** `GET /tasks/user/2`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Expected:** 200 OK with all tasks assigned to user ID 2

---

### View Tasks by Status
**Endpoint:** `GET /tasks/status/PENDING`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Expected:** 200 OK with all pending tasks

---

### View Tasks by Priority
**Endpoint:** `GET /tasks/priority/HIGH`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Expected:** 200 OK with all high priority tasks

---

### Search Tasks
**Endpoint:** `GET /tasks/search?keyword=design`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Expected:** 200 OK with matching tasks

---

### Assign Task to User
**Endpoint:** `PUT /tasks/1/assign/3`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Expected:** 200 OK

**Note:** Assigns task ID 1 to user ID 3

---

### View Task with Comments
**Endpoint:** `GET /tasks/1/details`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Expected:** 200 OK with task and all comments

---

### Delete Task
**Endpoint:** `DELETE /tasks/1`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Expected:** 200 OK

---

### Delete Project
**Endpoint:** `DELETE /projects/1`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Expected:** 200 OK

---

## ❗ Step 8: Error Testing

### Test 1: USER Tries to View All Tasks
**Endpoint:** `GET /tasks`  
**Auth:** Basic Auth (john@example.com / user123)

**Expected:** 403 Forbidden

**Error:**
```json
{
  "timestamp": "2026-04-03T10:30:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

---

### Test 2: USER Tries to View Dashboard
**Endpoint:** `GET /tasks/dashboard`  
**Auth:** Basic Auth (john@example.com / user123)

**Expected:** 403 Forbidden

---

### Test 3: USER Tries to View Another User's Task
**Endpoint:** `GET /tasks/5`  
**Auth:** Basic Auth (john@example.com / user123)

**Expected:** 403 Forbidden (if task 5 belongs to someone else)

**Error:**
```json
{
  "timestamp": "2026-04-03T10:30:00",
  "message": "You do not have permission to access this task",
  "status": 403
}
```

---

### Test 4: Wrong Password
**Endpoint:** `GET /tasks/my`  
**Auth:** Basic Auth (john@example.com / wrongpassword)

**Expected:** 401 Unauthorized

---

### Test 5: No Authentication
**Endpoint:** `GET /tasks/my`  
**Auth:** None

**Expected:** 401 Unauthorized

---

### Test 6: ADMIN Tries to Assign Task to Self
**Endpoint:** `POST /tasks`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Body:**
```json
{
  "title": "My Task",
  "assignedTo": {
    "id": 1
  },
  "project": {
    "id": 1
  }
}
```

**Expected:** 400 Bad Request

**Error:**
```json
{
  "timestamp": "2026-04-03T10:30:00",
  "message": "Admin cannot assign task to themselves",
  "status": 400
}
```

---

### Test 7: ADMIN Creates Task Without assignedTo
**Endpoint:** `POST /tasks`  
**Auth:** Basic Auth (admin@example.com / admin123)

**Body:**
```json
{
  "title": "Unassigned Task",
  "project": {
    "id": 1
  }
}
```

**Expected:** 400 Bad Request

**Error:**
```json
{
  "timestamp": "2026-04-03T10:30:00",
  "message": "Admin must assign task to a user",
  "status": 400
}
```

---

### Test 8: Create Task with Past Due Date
**Endpoint:** `POST /tasks`  
**Auth:** Basic Auth (john@example.com / user123)

**Body:**
```json
{
  "title": "Old Task",
  "dueDate": "2026-03-01",
  "project": {
    "id": 1
  }
}
```

**Expected:** 400 Bad Request

**Error:**
```json
{
  "timestamp": "2026-04-03T10:30:00",
  "message": "Due date cannot be in the past",
  "status": 400
}
```

---

### Test 9: Update Incomplete Task with Past Due Date
**Endpoint:** `PUT /tasks/1`  
**Auth:** Basic Auth (john@example.com / user123)

**Body:**
```json
{
  "status": "IN_PROGRESS",
  "dueDate": "2026-03-01"
}
```

**Expected:** 400 Bad Request

**Error:**
```json
{
  "timestamp": "2026-04-03T10:30:00",
  "message": "Cannot set past due date for incomplete tasks",
  "status": 400
}
```

**Note:** Past due dates are only allowed for completed (DONE) tasks.

---

## 📋 Quick Reference

### Status Values
- `PENDING` (default)
- `IN_PROGRESS`
- `DONE`

### Priority Values
- `LOW`
- `MEDIUM`
- `HIGH`

### Role Values
- `ADMIN`
- `USER`

---

## 🎤 VIVA Points

### 1. Authentication
**Q: What authentication method is used?**  
A: Basic Authentication with email and password.

### 2. Role-Based Access
**Q: What's the difference between ADMIN and USER?**  
A: ADMIN can view all tasks and manage everything. USER can only view and update their own tasks.

### 3. User-Specific API
**Q: How does `/tasks/my` work?**  
A: It uses Spring Security to identify the logged-in user. ADMIN sees all tasks, USER sees only their own.

### 4. Task Assignment
**Q: How does task creation differ for ADMIN vs USER?**  
A: ADMIN must assign to another user (not themselves). USER tasks are auto-assigned to themselves.

### 5. Security
**Q: How do you prevent users from accessing other users' tasks?**  
A: Service layer validates ownership. If USER tries to access a task not assigned to them, they get 403 Forbidden.

### 6. Delegation Workflow
**Q: Why can't ADMIN assign tasks to themselves?**  
A: To enforce proper delegation. ADMIN manages work, USER executes work.

### 7. Date Validation
**Q: What happens if someone tries to create a task with a past due date?**  
A: The system validates due dates and returns 400 Bad Request with error message "Due date cannot be in the past". This prevents data entry errors.

### 8. Overdue Tasks
**Q: How does the system handle overdue tasks?**  
A: The system has a `getOverdueTasks()` API that returns all tasks where due date is before today and status is not DONE. The admin dashboard shows the overdue task count. Tasks also have an `isOverdue()` method to check their status.

### 9. Update Validation
**Q: Can you change a task's due date to a past date?**  
A: Only if the task status is DONE. For PENDING or IN_PROGRESS tasks, the system prevents setting past due dates to maintain data integrity.

---

## ✅ Testing Checklist

- [ ] Create ADMIN user
- [ ] Create USER
- [ ] Login as ADMIN
- [ ] Create project
- [ ] Create task assigned to USER
- [ ] Login as USER
- [ ] View my tasks
- [ ] Update task status
- [ ] Add comment
- [ ] Try to view all tasks (should fail)
- [ ] Login as ADMIN
- [ ] View dashboard
- [ ] View all tasks
- [ ] Assign task to user
- [ ] Delete task

---

## 🎯 Summary

This API provides:
- ✅ User registration and authentication
- ✅ Role-based access control (ADMIN vs USER)
- ✅ Project and task management
- ✅ Comment system with auto-populated user
- ✅ Dashboard analytics (ADMIN only)
- ✅ Ownership validation
- ✅ Proper delegation workflow
- ✅ Date validation (no past due dates for new/incomplete tasks)
- ✅ Overdue task tracking

**Tech Stack:** Spring Boot, Spring Security, JPA, MySQL

**Port:** http://localhost:8080

---

**Happy Testing! 🚀**
