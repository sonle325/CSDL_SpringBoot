package com.qlcvdn.taskmanagement.repository;

import com.qlcvdn.taskmanagement.entity.ChecklistItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChecklistItemRepository extends JpaRepository<ChecklistItem, String> {
    List<ChecklistItem> findByChecklistChecklistId(String checklistId);
}

