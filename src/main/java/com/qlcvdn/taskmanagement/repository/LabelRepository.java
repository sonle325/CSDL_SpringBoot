package com.qlcvdn.taskmanagement.repository;

import com.qlcvdn.taskmanagement.entity.Label;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LabelRepository extends JpaRepository<Label, String> {
    List<Label> findByTeamTeamId(String teamId);
}

