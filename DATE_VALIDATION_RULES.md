# Date/Time Validation Rules

## ✅ Implemented Validations

### 1. Task Creation (`POST /tasks`)

**Rule:** Due date must be today or in the future

**Validation:**
```java
if (task.getDueDate() != null && task.getDueDate().isBefore(LocalDate.now())) {
    throw new IllegalArgumentException("Due date cannot be in the past");
}
```

**Error Response:**
- Status: 400 Bad Request
- Message: "Due date cannot be in the past"

**Example:**
```json
// ❌ INVALID - Past date
{
  "title": "Old Task",
  "dueDate": "2026-03-01"
}

// ✅ VALID - Today or future
{
  "title": "New Task",
  "dueDate": "2026-04-15"
}
```

---

### 2. Task Update (`PUT /tasks/{id}`)

**Rule:** Cannot set past due date for incomplete tasks

**Validation:**
```java
if (task.getStatus() != Task.Status.DONE && 
    taskDetails.getDueDate().isBefore(LocalDate.now())) {
    throw new IllegalArgumentException("Cannot set past due date for incomplete tasks");
}
```

**Error Response:**
- Status: 400 Bad Request
- Message: "Cannot set past due date for incomplete tasks"

**Allowed Scenarios:**
- ✅ Set future date for any task
- ✅ Set past date if status = DONE (for historical records)
- ❌ Set past date if status = PENDING or IN_PROGRESS

**Examples:**
```json
// ❌ INVALID - Past date for incomplete task
{
  "status": "IN_PROGRESS",
  "dueDate": "2026-03-01"
}

// ✅ VALID - Past date for completed task
{
  "status": "DONE",
  "dueDate": "2026-03-01"
}

// ✅ VALID - Future date for any task
{
  "status": "IN_PROGRESS",
  "dueDate": "2026-05-01"
}
```

---

### 3. Overdue Task Detection

**Method:** `isOverdue()` in Task entity

**Logic:**
```java
public boolean isOverdue() {
    return dueDate != null && 
           dueDate.isBefore(LocalDate.now()) && 
           status != Status.DONE;
}
```

**Conditions:**
- Has a due date
- Due date is before today
- Status is not DONE

**Usage:**
- `GET /tasks/overdue` - Returns all overdue tasks
- Dashboard shows overdue count
- Can be used in UI to highlight overdue tasks

---

## 📊 Automatic Timestamps

### createdAt
- Set automatically when entity is created
- Never changes
- Uses `@PrePersist` hook

### updatedAt
- Set automatically when entity is created
- Updates automatically on every modification
- Uses `@PreUpdate` hook

**Entities with timestamps:**
- Task (createdAt, updatedAt)
- Project (createdAt, updatedAt)
- User (createdAt, updatedAt)
- Comment (createdAt only - comments are not edited)

---

## 🎤 Viva Answers

**Q: What happens if due date is in the past?**
A: The system validates due dates during task creation and update. If a user tries to set a past due date for an incomplete task, the system throws an IllegalArgumentException with a 400 Bad Request error. This prevents data entry errors and maintains data integrity.

**Q: Can you update a task's due date to a past date?**
A: Only if the task status is DONE. For PENDING or IN_PROGRESS tasks, the system prevents setting past due dates to ensure data integrity.

**Q: How does the system track overdue tasks?**
A: The Task entity has an isOverdue() method that checks if the due date is before today and status is not DONE. The system provides a GET /tasks/overdue API that returns all overdue tasks, and the admin dashboard displays the overdue task count.

**Q: What are createdAt and updatedAt?**
A: These are automatic timestamp fields. createdAt records when an entity was created and never changes. updatedAt records the last modification time and updates automatically whenever the entity is modified using JPA lifecycle hooks (@PrePersist and @PreUpdate).

---

## 🔧 Technical Implementation

### Location
- **Service Layer:** `TaskService.java` - Business logic validation
- **Entity Layer:** `Task.java` - Helper method for overdue check
- **Exception Handling:** `GlobalExceptionHandler.java` - Converts IllegalArgumentException to 400 response

### Benefits
1. **Data Integrity:** Prevents invalid dates in database
2. **User Experience:** Clear error messages
3. **Business Logic:** Enforces realistic task management
4. **Audit Trail:** Automatic timestamps for tracking
5. **Flexibility:** Allows past dates for completed tasks (historical records)

---

## 📝 Testing Scenarios

### Test 1: Create task with past date
- Request: POST /tasks with dueDate = "2026-03-01"
- Expected: 400 Bad Request

### Test 2: Create task with future date
- Request: POST /tasks with dueDate = "2026-05-01"
- Expected: 201 Created

### Test 3: Update incomplete task with past date
- Request: PUT /tasks/1 with status = "IN_PROGRESS", dueDate = "2026-03-01"
- Expected: 400 Bad Request

### Test 4: Update completed task with past date
- Request: PUT /tasks/1 with status = "DONE", dueDate = "2026-03-01"
- Expected: 200 OK

### Test 5: Get overdue tasks
- Request: GET /tasks/overdue
- Expected: 200 OK with list of overdue tasks

### Test 6: Dashboard shows overdue count
- Request: GET /tasks/dashboard
- Expected: 200 OK with "overdueTasks" count
