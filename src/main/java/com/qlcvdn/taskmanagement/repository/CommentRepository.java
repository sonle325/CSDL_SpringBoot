package com.qlcvdn.taskmanagement.repository;

import com.qlcvdn.taskmanagement.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, String> {
    List<Comment> findByTaskTaskId(String taskId);
    List<Comment> findByUserUserId(String userId);
}

