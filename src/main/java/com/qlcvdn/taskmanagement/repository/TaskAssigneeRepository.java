package com.qlcvdn.taskmanagement.repository;

import com.qlcvdn.taskmanagement.entity.TaskAssignee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskAssigneeRepository extends JpaRepository<TaskAssignee, TaskAssignee.TaskAssigneeId> {
    List<TaskAssignee> findByTaskId(String taskId);
    List<TaskAssignee> findByUserId(String userId);
    boolean existsByTaskIdAndUserId(String taskId, String userId);
}

