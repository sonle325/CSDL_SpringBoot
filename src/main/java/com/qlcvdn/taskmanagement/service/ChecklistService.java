package com.qlcvdn.taskmanagement.service;

import com.qlcvdn.taskmanagement.entity.Checklist;
import com.qlcvdn.taskmanagement.entity.ChecklistItem;
import com.qlcvdn.taskmanagement.repository.ChecklistRepository;
import com.qlcvdn.taskmanagement.repository.ChecklistItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ChecklistService {
    @Autowired
    private ChecklistRepository checklistRepository;
    
    @Autowired
    private ChecklistItemRepository checklistItemRepository;
    
    public List<Checklist> getAllChecklists() {
        return checklistRepository.findAll();
    }
    
    public Optional<Checklist> getChecklistById(String checklistId) {
        return checklistRepository.findById(checklistId);
    }
    
    public List<Checklist> getChecklistsByTaskId(String taskId) {
        return checklistRepository.findByTaskTaskId(taskId);
    }
    
    public Checklist createChecklist(Checklist checklist) {
        return checklistRepository.save(checklist);
    }
    
    public Checklist updateChecklist(Checklist checklist) {
        return checklistRepository.save(checklist);
    }
    
    public void deleteChecklist(String checklistId) {
        checklistRepository.deleteById(checklistId);
    }
    
    public ChecklistItem createChecklistItem(ChecklistItem item) {
        return checklistItemRepository.save(item);
    }
    
    public ChecklistItem updateChecklistItem(ChecklistItem item) {
        return checklistItemRepository.save(item);
    }
    
    public void deleteChecklistItem(String itemId) {
        checklistItemRepository.deleteById(itemId);
    }
    
    public List<ChecklistItem> getItemsByChecklistId(String checklistId) {
        return checklistItemRepository.findByChecklistChecklistId(checklistId);
    }
}

