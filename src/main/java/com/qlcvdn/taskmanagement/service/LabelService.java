package com.qlcvdn.taskmanagement.service;

import com.qlcvdn.taskmanagement.entity.Label;
import com.qlcvdn.taskmanagement.repository.LabelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LabelService {
    @Autowired
    private LabelRepository labelRepository;
    
    public List<Label> getAllLabels() {
        return labelRepository.findAll();
    }
    
    public Optional<Label> getLabelById(String labelId) {
        return labelRepository.findById(labelId);
    }
    
    public List<Label> getLabelsByTeamId(String teamId) {
        return labelRepository.findByTeamTeamId(teamId);
    }
    
    public Label createLabel(Label label) {
        return labelRepository.save(label);
    }
    
    public Label updateLabel(Label label) {
        return labelRepository.save(label);
    }
    
    public void deleteLabel(String labelId) {
        labelRepository.deleteById(labelId);
    }
}

