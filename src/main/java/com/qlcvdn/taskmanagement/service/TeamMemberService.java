package com.qlcvdn.taskmanagement.service;

import com.qlcvdn.taskmanagement.entity.TeamMember;
import com.qlcvdn.taskmanagement.repository.TeamMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamMemberService {
    @Autowired
    private TeamMemberRepository teamMemberRepository;
    
    public List<TeamMember> getMembersByTeamId(String teamId) {
        return teamMemberRepository.findByTeamId(teamId);
    }
    
    public List<TeamMember> getTeamsByUserId(String userId) {
        return teamMemberRepository.findByUserId(userId);
    }
    
    public TeamMember createTeamMember(TeamMember teamMember) {
        return teamMemberRepository.save(teamMember);
    }
    
    public void deleteTeamMember(String teamId, String userId) {
        teamMemberRepository.deleteById(new TeamMember.TeamMemberId(teamId, userId));
    }
}

