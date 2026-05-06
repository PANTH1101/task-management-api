package com.taskmanagement.service;

import com.taskmanagement.entity.Project;
import com.taskmanagement.entity.Task;
import com.taskmanagement.entity.User;
import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private ProjectService projectService;
    
    @Transactional
    public Task createTask(Task task) {
        User currentUser = getCurrentAuthenticatedUser();
        
        // Validate due date - must be today or in the future
        if (task.getDueDate() != null && task.getDueDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Due date cannot be in the past");
        }
        
        // Role-based assignment logic
        if (currentUser.getRole() == User.Role.ADMIN) {
            // ADMIN must assign task to someone else
            if (task.getAssignedTo() == null || task.getAssignedTo().getId() == null) {
                throw new IllegalArgumentException("Admin must assign task to a user");
            }
            
            User assignedUser = userService.getUserById(task.getAssignedTo().getId());
            
            // Prevent admin from assigning task to themselves
            if (assignedUser.getId().equals(currentUser.getId())) {
                throw new IllegalArgumentException("Admin cannot assign task to themselves");
            }
            
            task.setAssignedTo(assignedUser);
        } else {
            // USER can only create tasks for themselves
            // Override any assignedTo from request with current user
            task.setAssignedTo(currentUser);
        }
        
        // Validate and set project
        if (task.getProject() != null && task.getProject().getId() != null) {
            Project project = projectService.getProjectById(task.getProject().getId());
            task.setProject(project);
        }
        
        return taskRepository.save(task);
    }
    
    @Transactional(readOnly = true)
    public List<Task> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        tasks.forEach(this::initializeLazyRelationships);
        return tasks;
    }
    
    @Transactional(readOnly = true)
    public Task getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        
        // Validate ownership for non-admin users
        validateTaskAccess(task);
        
        initializeLazyRelationships(task);
        return task;
    }
    
    @Transactional(readOnly = true)
    public Task getTaskWithComments(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        
        // Validate ownership for non-admin users
        validateTaskAccess(task);
        
        initializeLazyRelationships(task);
        // Initialize comments
        task.getComments().forEach(comment -> {
            if (comment.getUser() != null) {
                comment.getUser().getName();
            }
        });
        return task;
    }
    
    @Transactional
    public Task updateTask(Long id, Task taskDetails) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        
        // Validate ownership for non-admin users
        validateTaskAccess(task);
        
        if (taskDetails.getTitle() != null) {
            task.setTitle(taskDetails.getTitle());
        }
        if (taskDetails.getDescription() != null) {
            task.setDescription(taskDetails.getDescription());
        }
        if (taskDetails.getStatus() != null) {
            task.setStatus(taskDetails.getStatus());
        }
        if (taskDetails.getPriority() != null) {
            task.setPriority(taskDetails.getPriority());
        }
        if (taskDetails.getDueDate() != null) {
            // Validate due date based on task status
            // Only allow past dates for completed tasks
            if (task.getStatus() != Task.Status.DONE && 
                taskDetails.getDueDate().isBefore(LocalDate.now())) {
                throw new IllegalArgumentException("Cannot set past due date for incomplete tasks");
            }
            task.setDueDate(taskDetails.getDueDate());
        }
        
        Task updatedTask = taskRepository.save(task);
        initializeLazyRelationships(updatedTask);
        return updatedTask;
    }
    
    /**
     * Validate if current user has access to the task
     * ADMIN: Full access
     * USER: Only assigned tasks
     */
    private void validateTaskAccess(Task task) {
        User currentUser = getCurrentAuthenticatedUser();
        
        // ADMIN has full access
        if (currentUser.getRole() == User.Role.ADMIN) {
            return;
        }
        
        // USER can only access their own tasks
        if (task.getAssignedTo() == null || 
            !task.getAssignedTo().getEmail().equals(currentUser.getEmail())) {
            throw new com.taskmanagement.exception.AccessDeniedException(
                "You do not have permission to access this task"
            );
        }
    }
    
    @Transactional
    public Task updateTaskStatus(Long id, Task.Status status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        task.setStatus(status);
        Task updatedTask = taskRepository.save(task);
        initializeLazyRelationships(updatedTask);
        return updatedTask;
    }
    
    @Transactional
    public Task assignTask(Long taskId, Long userId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        User user = userService.getUserById(userId);
        task.setAssignedTo(user);
        Task updatedTask = taskRepository.save(task);
        initializeLazyRelationships(updatedTask);
        return updatedTask;
    }
    
    @Transactional(readOnly = true)
    public List<Task> getTasksByUser(Long userId) {
        List<Task> tasks = taskRepository.findByAssignedToId(userId);
        tasks.forEach(this::initializeLazyRelationships);
        return tasks;
    }
    
    @Transactional(readOnly = true)
    public List<Task> getMyTasks() {
        User currentUser = getCurrentAuthenticatedUser();
        List<Task> tasks;
        
        // ADMIN can see all tasks, USER can only see their own
        if (currentUser.getRole() == User.Role.ADMIN) {
            tasks = taskRepository.findAll();
        } else {
            tasks = taskRepository.findByAssignedToEmail(currentUser.getEmail());
        }
        
        tasks.forEach(this::initializeLazyRelationships);
        return tasks;
    }
    
    @Transactional(readOnly = true)
    public List<Task> getMyTasksByStatus(Task.Status status) {
        User currentUser = getCurrentAuthenticatedUser();
        List<Task> tasks;
        
        // ADMIN can see all tasks with status, USER can only see their own
        if (currentUser.getRole() == User.Role.ADMIN) {
            tasks = taskRepository.findByStatus(status);
        } else {
            tasks = taskRepository.findByAssignedToEmailAndStatus(currentUser.getEmail(), status);
        }
        
        tasks.forEach(this::initializeLazyRelationships);
        return tasks;
    }
    
    @Transactional(readOnly = true)
    public List<Task> getMyTasksByPriority(Task.Priority priority) {
        User currentUser = getCurrentAuthenticatedUser();
        List<Task> tasks;
        
        // ADMIN can see all tasks with priority, USER can only see their own
        if (currentUser.getRole() == User.Role.ADMIN) {
            tasks = taskRepository.findByPriority(priority);
        } else {
            tasks = taskRepository.findByAssignedToEmailAndPriority(currentUser.getEmail(), priority);
        }
        
        tasks.forEach(this::initializeLazyRelationships);
        return tasks;
    }
    
    /**
     * Get the currently authenticated user from Spring Security context
     */
    private User getCurrentAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        return userService.getUserByEmail(email);
    }
    
    @Transactional(readOnly = true)
    public List<Task> getTasksByProject(Long projectId) {
        List<Task> tasks = taskRepository.findByProjectId(projectId);
        tasks.forEach(this::initializeLazyRelationships);
        return tasks;
    }
    
    @Transactional(readOnly = true)
    public List<Task> getTasksByStatus(Task.Status status) {
        List<Task> tasks = taskRepository.findByStatus(status);
        tasks.forEach(this::initializeLazyRelationships);
        return tasks;
    }
    
    @Transactional(readOnly = true)
    public List<Task> getTasksByPriority(Task.Priority priority) {
        List<Task> tasks = taskRepository.findByPriority(priority);
        tasks.forEach(this::initializeLazyRelationships);
        return tasks;
    }
    
    @Transactional(readOnly = true)
    public List<Task> searchTasks(String keyword) {
        List<Task> tasks = taskRepository.findByTitleContainingIgnoreCase(keyword);
        tasks.forEach(this::initializeLazyRelationships);
        return tasks;
    }
    
    @Transactional(readOnly = true)
    public List<Task> getOverdueTasks() {
        List<Task> tasks = taskRepository.findOverdueTasks(LocalDate.now());
        tasks.forEach(this::initializeLazyRelationships);
        return tasks;
    }
    
    @Transactional(readOnly = true)
    public Map<String, Long> getDashboard() {
        Map<String, Long> dashboard = new HashMap<>();
        dashboard.put("totalTasks", taskRepository.count());
        dashboard.put("pendingTasks", taskRepository.countByStatus(Task.Status.PENDING));
        dashboard.put("inProgressTasks", taskRepository.countByStatus(Task.Status.IN_PROGRESS));
        dashboard.put("completedTasks", taskRepository.countByStatus(Task.Status.DONE));
        dashboard.put("overdueTasks", taskRepository.countOverdueTasks(LocalDate.now()));
        return dashboard;
    }
    
    @Transactional
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        taskRepository.delete(task);
    }
    
    @Transactional
    public void deleteTasksByProject(Long projectId) {
        List<Task> tasks = taskRepository.findByProjectId(projectId);
        taskRepository.deleteAll(tasks);
    }
    
    private void initializeLazyRelationships(Task task) {
        if (task.getAssignedTo() != null) {
            task.getAssignedTo().getName();
        }
        if (task.getProject() != null) {
            task.getProject().getTitle();
        }
    }
}
