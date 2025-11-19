package com.qlcvdn.taskmanagement.service;

import com.qlcvdn.taskmanagement.entity.ProjectMember;
import com.qlcvdn.taskmanagement.repository.ProjectMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectMemberService {
    @Autowired
    private ProjectMemberRepository projectMemberRepository;

    public List<ProjectMember> getMembersByProjectId(String projectId) {
        return projectMemberRepository.findByProjectId(projectId);
    }

    public List<ProjectMember> getProjectsByUserId(String userId) {
        return projectMemberRepository.findByUserId(userId);
    }

    public ProjectMember createProjectMember(ProjectMember projectMember) {
        return projectMemberRepository.save(projectMember);
    }

    public boolean existsByProjectIdAndUserId(String projectId, String userId) {
        return projectMemberRepository.existsByProjectIdAndUserId(projectId, userId);
    }

    public void deleteProjectMember(String projectId, String userId) {
        projectMemberRepository.deleteById(new ProjectMember.ProjectMemberId(projectId, userId));
    }
}

