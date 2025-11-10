package com.qlcvdn.taskmanagement.repository;

import com.qlcvdn.taskmanagement.entity.TaskLabel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskLabelRepository extends JpaRepository<TaskLabel, TaskLabel.TaskLabelId> {
    List<TaskLabel> findByTaskId(String taskId);
    List<TaskLabel> findByLabelId(String labelId);
}

