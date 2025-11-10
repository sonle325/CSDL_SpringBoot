package com.qlcvdn.taskmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Table(name = "task_labels")
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(TaskLabel.TaskLabelId.class)
public class TaskLabel {
    @Id
    @Column(name = "task_id")
    private String taskId;
    
    @Id
    @Column(name = "label_id")
    private String labelId;
    
    @ManyToOne
    @JoinColumn(name = "task_id", insertable = false, updatable = false)
    private Task task;
    
    @ManyToOne
    @JoinColumn(name = "label_id", insertable = false, updatable = false)
    private Label label;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TaskLabelId implements Serializable {
        private String taskId;
        private String labelId;
    }
}

