package com.taskmanagement.repository;

import com.taskmanagement.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAssignedToId(Long userId);
    List<Task> findByAssignedToEmail(String email);
    List<Task> findByAssignedToEmailAndStatus(String email, Task.Status status);
    List<Task> findByAssignedToEmailAndPriority(String email, Task.Priority priority);
    List<Task> findByProjectId(Long projectId);
    List<Task> findByStatus(Task.Status status);
    List<Task> findByPriority(Task.Priority priority);
    List<Task> findByTitleContainingIgnoreCase(String keyword);
    
    @Query("SELECT t FROM Task t WHERE t.dueDate < :currentDate AND t.status != 'DONE'")
    List<Task> findOverdueTasks(LocalDate currentDate);
    
    long countByStatus(Task.Status status);
    
    @Query("SELECT COUNT(t) FROM Task t WHERE t.dueDate < :currentDate AND t.status != 'DONE'")
    long countOverdueTasks(LocalDate currentDate);
}
