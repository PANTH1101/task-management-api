package com.taskmanagement.controller;

import com.taskmanagement.entity.Comment;
import com.taskmanagement.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TaskCommentController {
    
    @Autowired
    private CommentService commentService;
    
    @PostMapping("/{taskId}/comments")
    public ResponseEntity<Comment> addCommentToTask(@PathVariable Long taskId, @RequestBody Comment comment) {
        comment.getTask().setId(taskId);
        Comment createdComment = commentService.createComment(comment);
        return new ResponseEntity<>(createdComment, HttpStatus.CREATED);
    }
}
