package com.qlcvdn.taskmanagement.service;

import com.qlcvdn.taskmanagement.entity.Team;
import com.qlcvdn.taskmanagement.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TeamService {
    @Autowired
    private TeamRepository teamRepository;
    
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }
    
    public Optional<Team> getTeamById(String teamId) {
        return teamRepository.findById(teamId);
    }
    
    public Team createTeam(Team team) {
        if (team.getCreatedAt() == null) {
            team.setCreatedAt(LocalDateTime.now());
        }
        return teamRepository.save(team);
    }
    
    public Team updateTeam(Team team) {
        return teamRepository.save(team);
    }
    
    public void deleteTeam(String teamId) {
        teamRepository.deleteById(teamId);
    }
}

