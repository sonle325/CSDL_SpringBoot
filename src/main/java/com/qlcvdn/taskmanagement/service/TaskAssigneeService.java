package com.qlcvdn.taskmanagement.service;

import com.qlcvdn.taskmanagement.entity.TaskAssignee;
import com.qlcvdn.taskmanagement.repository.TaskAssigneeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskAssigneeService {
    @Autowired
    private TaskAssigneeRepository taskAssigneeRepository;
    
    public List<TaskAssignee> getAssigneesByTaskId(String taskId) {
        return taskAssigneeRepository.findByTaskId(taskId);
    }
    
    public List<TaskAssignee> getTasksByUserId(String userId) {
        return taskAssigneeRepository.findByUserId(userId);
    }
    
    public TaskAssignee createTaskAssignee(TaskAssignee taskAssignee) {
        return taskAssigneeRepository.save(taskAssignee);
    }
    
    public void deleteTaskAssignee(String taskId, String userId) {
        taskAssigneeRepository.deleteById(new TaskAssignee.TaskAssigneeId(taskId, userId));
    }
}

