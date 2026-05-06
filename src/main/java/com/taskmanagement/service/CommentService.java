package com.taskmanagement.service;

import com.taskmanagement.entity.Comment;
import com.taskmanagement.entity.Task;
import com.taskmanagement.entity.User;
import com.taskmanagement.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommentService {
    
    @Autowired
    private CommentRepository commentRepository;
    
    @Autowired
    private TaskService taskService;
    
    @Autowired
    private UserService userService;
    
    @Transactional
    public Comment createComment(Comment comment) {
        // Automatically set user from authenticated session
        User currentUser = getCurrentAuthenticatedUser();
        comment.setUser(currentUser);
        
        // Validate and set task
        if (comment.getTask() != null && comment.getTask().getId() != null) {
            Task task = taskService.getTaskById(comment.getTask().getId());
            // getTaskById already validates ownership
            comment.setTask(task);
        }
        
        return commentRepository.save(comment);
    }
    
    @Transactional(readOnly = true)
    public List<Comment> getCommentsByTaskId(Long taskId) {
        // First validate user has access to this task
        Task task = taskService.getTaskById(taskId);
        // getTaskById already validates ownership
        
        List<Comment> comments = commentRepository.findByTaskId(taskId);
        // Initialize lazy relationships
        comments.forEach(comment -> {
            if (comment.getUser() != null) {
                comment.getUser().getName();
            }
            if (comment.getTask() != null) {
                comment.getTask().getTitle();
            }
        });
        return comments;
    }
    
    /**
     * Get the currently authenticated user from Spring Security context
     */
    private User getCurrentAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        return userService.getUserByEmail(email);
    }
}
