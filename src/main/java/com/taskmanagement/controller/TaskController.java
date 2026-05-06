package com.taskmanagement.controller;

import com.taskmanagement.dto.MessageResponse;
import com.taskmanagement.entity.Task;
import com.taskmanagement.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    // Authenticated users can create tasks
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task createdTask = taskService.createTask(task);
        return new ResponseEntity<>(createdTask, HttpStatus.CREATED);
    }
    
    // ADMIN ONLY - View all tasks
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }
    
    // USER + ADMIN - View specific task (with ownership validation)
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }
    
    // USER + ADMIN - View task with comments (with ownership validation)
    @GetMapping("/{id}/details")
    public ResponseEntity<Task> getTaskWithComments(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskWithComments(id));
    }
    
    // USER + ADMIN - Update task (with ownership validation)
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task task) {
        Task updatedTask = taskService.updateTask(id, task);
        return ResponseEntity.ok(updatedTask);
    }
    
    // ADMIN ONLY - Assign task to user
    @PutMapping("/{taskId}/assign/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Task> assignTask(@PathVariable Long taskId, @PathVariable Long userId) {
        Task task = taskService.assignTask(taskId, userId);
        return ResponseEntity.ok(task);
    }
    
    // USER + ADMIN - Get my tasks (ADMIN sees all, USER sees own)
    @GetMapping("/my")
    public ResponseEntity<List<Task>> getMyTasks() {
        return ResponseEntity.ok(taskService.getMyTasks());
    }
    
    // USER + ADMIN - Get my tasks by status
    @GetMapping("/my/status/{status}")
    public ResponseEntity<List<Task>> getMyTasksByStatus(@PathVariable Task.Status status) {
        return ResponseEntity.ok(taskService.getMyTasksByStatus(status));
    }
    
    // USER + ADMIN - Get my tasks by priority
    @GetMapping("/my/priority/{priority}")
    public ResponseEntity<List<Task>> getMyTasksByPriority(@PathVariable Task.Priority priority) {
        return ResponseEntity.ok(taskService.getMyTasksByPriority(priority));
    }
    
    // ADMIN ONLY - View tasks by user
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Task>> getTasksByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(taskService.getTasksByUser(userId));
    }
    
    // ADMIN ONLY - View tasks by project
    @GetMapping("/project/{projectId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Task>> getTasksByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(taskService.getTasksByProject(projectId));
    }
    
    // ADMIN ONLY - View tasks by status
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable Task.Status status) {
        return ResponseEntity.ok(taskService.getTasksByStatus(status));
    }
    
    // ADMIN ONLY - View tasks by priority
    @GetMapping("/priority/{priority}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Task>> getTasksByPriority(@PathVariable Task.Priority priority) {
        return ResponseEntity.ok(taskService.getTasksByPriority(priority));
    }
    
    // ADMIN ONLY - Search tasks
    @GetMapping("/search")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Task>> searchTasks(@RequestParam String keyword) {
        return ResponseEntity.ok(taskService.searchTasks(keyword));
    }
    
    // ADMIN ONLY - View overdue tasks
    @GetMapping("/overdue")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Task>> getOverdueTasks() {
        return ResponseEntity.ok(taskService.getOverdueTasks());
    }
    
    // ADMIN ONLY - View dashboard
    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Long>> getDashboard() {
        return ResponseEntity.ok(taskService.getDashboard());
    }
    
    // ADMIN ONLY - Delete task
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MessageResponse> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok(new MessageResponse("Task deleted successfully"));
    }
    
    // ADMIN ONLY - Delete tasks by project
    @DeleteMapping("/project/{projectId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MessageResponse> deleteTasksByProject(@PathVariable Long projectId) {
        taskService.deleteTasksByProject(projectId);
        return ResponseEntity.ok(new MessageResponse("All tasks for project deleted successfully"));
    }
}
