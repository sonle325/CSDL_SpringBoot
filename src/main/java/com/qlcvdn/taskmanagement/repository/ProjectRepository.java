package com.qlcvdn.taskmanagement.repository;

import com.qlcvdn.taskmanagement.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, String> {
    List<Project> findByTeamTeamId(String teamId);
}

