package com.qlcvdn.taskmanagement.service;

import com.qlcvdn.taskmanagement.entity.Project;
import com.qlcvdn.taskmanagement.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {
    @Autowired
    private ProjectRepository projectRepository;
    
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
    
    public Optional<Project> getProjectById(String projectId) {
        return projectRepository.findById(projectId);
    }
    
    public List<Project> getProjectsByTeamId(String teamId) {
        return projectRepository.findByTeamTeamId(teamId);
    }
    
    public Project createProject(Project project) {
        if (project.getCreatedAt() == null) {
            project.setCreatedAt(LocalDateTime.now());
        }
        return projectRepository.save(project);
    }
    
    public Project updateProject(Project project) {
        return projectRepository.save(project);
    }
    
    public void deleteProject(String projectId) {
        projectRepository.deleteById(projectId);
    }
}

