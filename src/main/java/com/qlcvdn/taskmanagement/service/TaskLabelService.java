package com.qlcvdn.taskmanagement.service;

import com.qlcvdn.taskmanagement.entity.TaskLabel;
import com.qlcvdn.taskmanagement.repository.TaskLabelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskLabelService {
    @Autowired
    private TaskLabelRepository taskLabelRepository;
    
    public List<TaskLabel> getTaskLabelsByTaskId(String taskId) {
        return taskLabelRepository.findByTaskId(taskId);
    }
    
    public List<TaskLabel> getTaskLabelsByLabelId(String labelId) {
        return taskLabelRepository.findByLabelId(labelId);
    }
    
    public TaskLabel createTaskLabel(TaskLabel taskLabel) {
        return taskLabelRepository.save(taskLabel);
    }
    
    public void deleteTaskLabel(String taskId, String labelId) {
        taskLabelRepository.deleteById(new TaskLabel.TaskLabelId(taskId, labelId));
    }
}

