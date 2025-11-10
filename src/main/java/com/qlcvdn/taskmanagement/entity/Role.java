package com.qlcvdn.taskmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    @Id
    @Column(name = "role_id", length = 10)
    private String roleId;
    
    @Column(name = "name", nullable = false, length = 50)
    private String name;
    
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL)
    private List<TeamMember> teamMembers;
    
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL)
    private List<ProjectMember> projectMembers;
}

