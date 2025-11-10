package com.qlcvdn.taskmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Table(name = "task_assignees")
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(TaskAssignee.TaskAssigneeId.class)
public class TaskAssignee {
    @Id
    @Column(name = "task_id")
    private String taskId;
    
    @Id
    @Column(name = "user_id")
    private String userId;
    
    @ManyToOne
    @JoinColumn(name = "task_id", insertable = false, updatable = false)
    private Task task;
    
    @ManyToOne
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User assignee;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TaskAssigneeId implements Serializable {
        private String taskId;
        private String userId;
    }
}

