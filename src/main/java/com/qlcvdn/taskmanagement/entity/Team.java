package com.qlcvdn.taskmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "teams")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Team {
    @Id
    @Column(name = "team_id", length = 20)
    private String teamId;
    
    @Column(name = "name", nullable = false, length = 100)
    private String name;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private List<TeamMember> members;
    
    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private List<Project> projects;
    
    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private List<Label> labels;
}

