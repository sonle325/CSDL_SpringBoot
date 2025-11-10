package com.qlcvdn.taskmanagement.controller;

import com.qlcvdn.taskmanagement.entity.*;
import com.qlcvdn.taskmanagement.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class WebController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private TeamService teamService;
    
    @Autowired
    private ProjectService projectService;
    
    @Autowired
    private TaskService taskService;
    
    @Autowired
    private CommentService commentService;
    
    @Autowired
    private ChecklistService checklistService;
    
    @Autowired
    private TaskAssigneeService taskAssigneeService;
    
    @Autowired
    private LabelService labelService;
    
    @Autowired
    private TaskLabelService taskLabelService;
    
    @Autowired
    private TeamMemberService teamMemberService;
    
    @Autowired
    private ProjectMemberService projectMemberService;
    
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        User user = userService.getUserByEmail(email).orElse(null);
        
        List<Task> allTasks = taskService.getAllTasks();
        long doneTasksCount = allTasks.stream().filter(t -> "Done".equals(t.getStatus())).count();
        List<Task> recentTasks = allTasks.stream().limit(10).collect(java.util.stream.Collectors.toList());
        
        model.addAttribute("user", user);
        model.addAttribute("teams", teamService.getAllTeams());
        model.addAttribute("projects", projectService.getAllProjects());
        model.addAttribute("tasks", allTasks);
        model.addAttribute("recentTasks", recentTasks);
        model.addAttribute("doneTasksCount", doneTasksCount);
        
        return "dashboard";
    }
    
    @GetMapping("/teams")
    public String teams(Model model) {
        model.addAttribute("teams", teamService.getAllTeams());
        return "teams";
    }
    
    @GetMapping("/teams/{teamId}")
    public String teamDetail(@PathVariable String teamId, Model model) {
        teamService.getTeamById(teamId).ifPresent(team -> {
            model.addAttribute("team", team);
            model.addAttribute("projects", projectService.getProjectsByTeamId(teamId));
            model.addAttribute("members", teamMemberService.getMembersByTeamId(teamId));
        });
        if (!model.containsAttribute("team")) {
            return "redirect:/teams";
        }
        return "team-detail";
    }
    
    @GetMapping("/projects")
    public String projects(Model model) {
        model.addAttribute("projects", projectService.getAllProjects());
        model.addAttribute("teams", teamService.getAllTeams());
        return "projects";
    }
    
    @GetMapping("/projects/{projectId}")
    public String projectDetail(@PathVariable String projectId, Model model) {
        projectService.getProjectById(projectId).ifPresent(project -> {
            model.addAttribute("project", project);
            model.addAttribute("tasks", taskService.getTasksByProjectId(projectId));
            model.addAttribute("members", projectMemberService.getMembersByProjectId(projectId));
        });
        if (!model.containsAttribute("project")) {
            return "redirect:/projects";
        }
        return "project-detail";
    }
    
    @GetMapping("/tasks")
    public String tasks(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        model.addAttribute("projects", projectService.getAllProjects());
        return "tasks";
    }
    
    @GetMapping("/tasks/{taskId}")
    public String taskDetail(@PathVariable String taskId, Model model) {
        taskService.getTaskById(taskId).ifPresent(task -> {
            model.addAttribute("task", task);
            model.addAttribute("comments", commentService.getCommentsByTaskId(taskId));
            model.addAttribute("checklists", checklistService.getChecklistsByTaskId(taskId));
            model.addAttribute("assignees", taskAssigneeService.getAssigneesByTaskId(taskId));
            model.addAttribute("taskLabels", taskLabelService.getTaskLabelsByTaskId(taskId));
            model.addAttribute("allUsers", userService.getAllUsers());
            model.addAttribute("allLabels", labelService.getAllLabels());
        });
        if (!model.containsAttribute("task")) {
            return "redirect:/tasks";
        }
        return "task-detail";
    }
    
    @GetMapping("/tasks/create")
    public String createTaskForm(@RequestParam(required = false) String projectId, Model model) {
        Task task = new Task();
        model.addAttribute("task", task);
        model.addAttribute("projects", projectService.getAllProjects());
        if (projectId != null) {
            projectService.getProjectById(projectId).ifPresent(task::setProject);
        }
        return "task-form";
    }
    
    @PostMapping("/tasks/create")
    public String createTask(@ModelAttribute Task task, @RequestParam String projectId) {
        projectService.getProjectById(projectId).ifPresent(task::setProject);
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        userService.getUserByEmail(email).ifPresent(task::setCreatedBy);
        
        // Generate task ID
        if (task.getTaskId() == null || task.getTaskId().isEmpty()) {
            task.setTaskId("TK" + System.currentTimeMillis());
        }
        
        taskService.createTask(task);
        return "redirect:/tasks";
    }
    
    @GetMapping("/tasks/{taskId}/edit")
    public String editTaskForm(@PathVariable String taskId, Model model) {
        taskService.getTaskById(taskId).ifPresent(task -> {
            model.addAttribute("task", task);
            model.addAttribute("projects", projectService.getAllProjects());
        });
        return "task-form";
    }
    
    @PostMapping("/tasks/{taskId}/edit")
    public String updateTask(@PathVariable String taskId, @ModelAttribute Task task, @RequestParam String projectId) {
        taskService.getTaskById(taskId).ifPresent(existingTask -> {
            // Preserve existing fields
            task.setTaskId(taskId);
            task.setCreatedBy(existingTask.getCreatedBy());
            task.setCreatedAt(existingTask.getCreatedAt());
            
            // Update project if provided
            projectService.getProjectById(projectId).ifPresent(task::setProject);
            
            taskService.updateTask(task);
        });
        return "redirect:/tasks/" + taskId;
    }
    
    @PostMapping("/tasks/{taskId}/delete")
    public String deleteTask(@PathVariable String taskId) {
        taskService.deleteTask(taskId);
        return "redirect:/tasks";
    }
    
    @PostMapping("/tasks/{taskId}/comments")
    public String addComment(@PathVariable String taskId, @RequestParam String body) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        userService.getUserByEmail(email).ifPresent(user -> {
            taskService.getTaskById(taskId).ifPresent(task -> {
                Comment comment = new Comment();
                comment.setCommentId("CM" + System.currentTimeMillis());
                comment.setTask(task);
                comment.setUser(user);
                comment.setBody(body);
                commentService.createComment(comment);
            });
        });
        return "redirect:/tasks/" + taskId;
    }
    
    @PostMapping("/tasks/{taskId}/assignees")
    public String assignUser(@PathVariable String taskId, @RequestParam String userId) {
        taskService.getTaskById(taskId).ifPresent(task -> {
            userService.getUserById(userId).ifPresent(user -> {
                // Check if already assigned
                if (!taskAssigneeService.getAssigneesByTaskId(taskId).stream()
                    .anyMatch(a -> a.getUserId().equals(userId))) {
                    TaskAssignee assignee = new TaskAssignee();
                    assignee.setTaskId(taskId);
                    assignee.setUserId(userId);
                    taskAssigneeService.createTaskAssignee(assignee);
                }
            });
        });
        return "redirect:/tasks/" + taskId;
    }
    
    @PostMapping("/tasks/{taskId}/assignees/{userId}/remove")
    public String removeAssignee(@PathVariable String taskId, @PathVariable String userId) {
        taskAssigneeService.deleteTaskAssignee(taskId, userId);
        return "redirect:/tasks/" + taskId;
    }
    
    @PostMapping("/tasks/{taskId}/labels")
    public String addLabel(@PathVariable String taskId, @RequestParam String labelId) {
        taskService.getTaskById(taskId).ifPresent(task -> {
            labelService.getLabelById(labelId).ifPresent(label -> {
                // Check if label already exists
                if (!taskLabelService.getTaskLabelsByTaskId(taskId).stream()
                    .anyMatch(tl -> tl.getLabelId().equals(labelId))) {
                    TaskLabel taskLabel = new TaskLabel();
                    taskLabel.setTaskId(taskId);
                    taskLabel.setLabelId(labelId);
                    taskLabelService.createTaskLabel(taskLabel);
                }
            });
        });
        return "redirect:/tasks/" + taskId;
    }
    
    @PostMapping("/tasks/{taskId}/labels/{labelId}/remove")
    public String removeLabel(@PathVariable String taskId, @PathVariable String labelId) {
        taskLabelService.deleteTaskLabel(taskId, labelId);
        return "redirect:/tasks/" + taskId;
    }
}

