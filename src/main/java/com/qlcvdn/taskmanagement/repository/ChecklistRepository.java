package com.qlcvdn.taskmanagement.repository;

import com.qlcvdn.taskmanagement.entity.Checklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChecklistRepository extends JpaRepository<Checklist, String> {
    List<Checklist> findByTaskTaskId(String taskId);
}

