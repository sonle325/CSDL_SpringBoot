package com.qlcvdn.taskmanagement.service;

import com.qlcvdn.taskmanagement.entity.Comment;
import com.qlcvdn.taskmanagement.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CommentService {
    @Autowired
    private CommentRepository commentRepository;
    
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }
    
    public Optional<Comment> getCommentById(String commentId) {
        return commentRepository.findById(commentId);
    }
    
    public List<Comment> getCommentsByTaskId(String taskId) {
        return commentRepository.findByTaskTaskId(taskId);
    }
    
    public Comment createComment(Comment comment) {
        if (comment.getCreatedAt() == null) {
            comment.setCreatedAt(LocalDateTime.now());
        }
        return commentRepository.save(comment);
    }
    
    public Comment updateComment(Comment comment) {
        return commentRepository.save(comment);
    }
    
    public void deleteComment(String commentId) {
        commentRepository.deleteById(commentId);
    }
}

