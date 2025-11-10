package com.qlcvdn.taskmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "checklist_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChecklistItem {
    @Id
    @Column(name = "item_id", length = 20)
    private String itemId;
    
    @ManyToOne
    @JoinColumn(name = "checklist_id", nullable = false)
    private Checklist checklist;
    
    @Column(name = "content", nullable = false, length = 500)
    private String content;
    
    @Column(name = "is_done", nullable = false)
    private Boolean isDone = false;
}

