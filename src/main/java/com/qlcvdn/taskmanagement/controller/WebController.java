package com.qlcvdn.taskmanagement.controller;

import com.qlcvdn.taskmanagement.entity.*;
import com.qlcvdn.taskmanagement.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.format.annotation.DateTimeFormat;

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
    private RoleService roleService;
    
    @Autowired
    private ProjectMemberService projectMemberService;
    
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
    
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }
    
    @PostMapping("/register")
    public String register(@RequestParam String fullName,
                          @RequestParam String email,
                          @RequestParam String password,
                          @RequestParam String confirmPassword,
                          Model model) {
        // Validate password match
        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Mật khẩu xác nhận không khớp!");
            return "register";
        }
        
        // Check if email already exists
        if (userService.getUserByEmail(email).isPresent()) {
            model.addAttribute("error", "Email này đã được sử dụng!");
            return "register";
        }
        
        // Create new user
        User newUser = new User();
        newUser.setUserId("U" + System.currentTimeMillis());
        newUser.setFullName(fullName);
        newUser.setEmail(email);
        newUser.setPasswordHash(userService.hashPassword(password));
        
        userService.createUser(newUser);
        
        // Redirect to login with success message
        return "redirect:/login?registered=true";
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
    
    @GetMapping("/teams/create")
    public String createTeamForm(Model model) {
        model.addAttribute("team", new Team());
        return "team-form";
    }
    
    @PostMapping("/teams/create")
    public String createTeam(@ModelAttribute Team team) {
        // Generate team ID if not provided
        if (team.getTeamId() == null || team.getTeamId().isEmpty()) {
            team.setTeamId("T_" + System.currentTimeMillis());
        }
        teamService.createTeam(team);
        return "redirect:/teams";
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
        model.addAttribute("allUsers", userService.getAllUsers());
        model.addAttribute("roles", roleService.getAllRoles());
        model.addAttribute("teamId", teamId);
        return "team-detail";
    }
    
    @GetMapping("/teams/{teamId}/edit")
    public String editTeamForm(@PathVariable String teamId, Model model) {
        teamService.getTeamById(teamId).ifPresent(team -> {
            model.addAttribute("team", team);
        });
        if (!model.containsAttribute("team")) {
            return "redirect:/teams";
        }
        return "team-form";
    }
    
    @PostMapping("/teams/{teamId}/edit")
    public String updateTeam(@PathVariable String teamId, @ModelAttribute Team team) {
        teamService.getTeamById(teamId).ifPresent(existingTeam -> {
            team.setTeamId(teamId);
            team.setCreatedAt(existingTeam.getCreatedAt());
            teamService.updateTeam(team);
        });
        return "redirect:/teams/" + teamId;
    }
    
    @PostMapping("/teams/{teamId}/delete")
    public String deleteTeam(@PathVariable String teamId) {
        teamService.deleteTeam(teamId);
        return "redirect:/teams";
    }
    
    @GetMapping("/projects")
    public String projects(Model model) {
        model.addAttribute("projects", projectService.getAllProjects());
        model.addAttribute("teams", teamService.getAllTeams());
        return "projects";
    }
    
    @GetMapping("/projects/create")
    public String createProjectForm(Model model) {
        model.addAttribute("project", new Project());
        model.addAttribute("teams", teamService.getAllTeams());
        return "project-form";
    }
    
    @PostMapping("/projects/create")
    public String createProject(@ModelAttribute Project project, @RequestParam String teamId) {
        // Generate project ID if not provided
        if (project.getProjectId() == null || project.getProjectId().isEmpty()) {
            project.setProjectId("P" + System.currentTimeMillis());
        }
        teamService.getTeamById(teamId).ifPresent(project::setTeam);
        projectService.createProject(project);
        return "redirect:/projects";
    }
    
    @GetMapping("/projects/{projectId}")
    public String projectDetail(@PathVariable String projectId, Model model) {
        Optional<Project> projectOpt = projectService.getProjectById(projectId);
        if (projectOpt.isEmpty()) {
            return "redirect:/projects";
        }

        Project project = projectOpt.get();
        model.addAttribute("project", project);
        model.addAttribute("tasks", taskService.getTasksByProjectId(projectId));
        model.addAttribute("members", projectMemberService.getMembersByProjectId(projectId));
        model.addAttribute("teamMembers", teamMemberService.getMembersByTeamId(project.getTeam().getTeamId()));
        model.addAttribute("allUsers", userService.getAllUsers());
        model.addAttribute("roles", roleService.getAllRoles());
        model.addAttribute("projectId", projectId);

        return "project-detail";
    }
    
    @GetMapping("/projects/{projectId}/edit")
    public String editProjectForm(@PathVariable String projectId, Model model) {
        projectService.getProjectById(projectId).ifPresent(project -> {
            model.addAttribute("project", project);
            model.addAttribute("teams", teamService.getAllTeams());
        });
        if (!model.containsAttribute("project")) {
            return "redirect:/projects";
        }
        return "project-form";
    }
    
    @PostMapping("/projects/{projectId}/edit")
    public String updateProject(@PathVariable String projectId, @ModelAttribute Project project, @RequestParam String teamId) {
        projectService.getProjectById(projectId).ifPresent(existingProject -> {
            project.setProjectId(projectId);
            project.setCreatedAt(existingProject.getCreatedAt());
            teamService.getTeamById(teamId).ifPresent(project::setTeam);
            projectService.updateProject(project);
        });
        return "redirect:/projects/" + projectId;
    }
    
    @PostMapping("/projects/{projectId}/delete")
    public String deleteProject(@PathVariable String projectId) {
        projectService.deleteProject(projectId);
        return "redirect:/projects";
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

    @PostMapping("/teams/{teamId}/members")
    public String addTeamMember(@PathVariable String teamId,
                                @RequestParam String userId,
                                @RequestParam String roleId,
                                RedirectAttributes redirectAttributes) {
        Optional<Team> teamOpt = teamService.getTeamById(teamId);
        if (teamOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("teamError", "Team không tồn tại!");
            return "redirect:/teams";
        }

        Optional<User> userOpt = userService.getUserById(userId);
        if (userOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("teamError", "Người dùng không tồn tại!");
            return "redirect:/teams/" + teamId;
        }

        Optional<Role> roleOpt = roleService.getRoleById(roleId);
        if (roleOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("teamError", "Vai trò không tồn tại!");
            return "redirect:/teams/" + teamId;
        }

        if (teamMemberService.existsByTeamIdAndUserId(teamId, userId)) {
            redirectAttributes.addFlashAttribute("teamError", "Người dùng đã là thành viên của team!");
            return "redirect:/teams/" + teamId;
        }

        TeamMember teamMember = new TeamMember();
        teamMember.setTeamId(teamId);
        teamMember.setUserId(userId);
        teamMember.setTeam(teamOpt.get());
        teamMember.setUser(userOpt.get());
        teamMember.setRole(roleOpt.get());

        teamMemberService.createTeamMember(teamMember);
        redirectAttributes.addFlashAttribute("teamSuccess", "Thêm thành viên thành công!");
        return "redirect:/teams/" + teamId;
    }

    @PostMapping("/teams/{teamId}/members/{userId}/remove")
    public String removeTeamMember(@PathVariable String teamId,
                                   @PathVariable String userId,
                                   RedirectAttributes redirectAttributes) {
        teamMemberService.deleteTeamMember(teamId, userId);
        redirectAttributes.addFlashAttribute("teamSuccess", "Đã xóa thành viên khỏi team!");
        return "redirect:/teams/" + teamId;
    }

    @PostMapping("/teams/{teamId}/projects")
    public String createProjectFromTeam(@PathVariable String teamId,
                                        @RequestParam("name") String projectName,
                                        @RequestParam(value = "description", required = false) String description,
                                        RedirectAttributes redirectAttributes) {
        Optional<Team> teamOpt = teamService.getTeamById(teamId);
        if (teamOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("teamError", "Team không tồn tại!");
            return "redirect:/teams";
        }

        if (projectName == null || projectName.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("teamError", "Tên dự án không được để trống!");
            return "redirect:/teams/" + teamId;
        }

        Project project = new Project();
        project.setProjectId("P" + System.currentTimeMillis());
        project.setTeam(teamOpt.get());
        project.setName(projectName.trim());
        project.setDescription(description);

        projectService.createProject(project);
        redirectAttributes.addFlashAttribute("teamSuccess", "Đã tạo dự án mới cho team!");
        return "redirect:/teams/" + teamId;
    }

    @PostMapping("/projects/{projectId}/members")
    public String addProjectMember(@PathVariable String projectId,
                                   @RequestParam String userId,
                                   @RequestParam String roleId,
                                   RedirectAttributes redirectAttributes) {
        Optional<Project> projectOpt = projectService.getProjectById(projectId);
        if (projectOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("projectError", "Project không tồn tại!");
            return "redirect:/projects";
        }

        Optional<User> userOpt = userService.getUserById(userId);
        if (userOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("projectError", "Người dùng không tồn tại!");
            return "redirect:/projects/" + projectId;
        }

        Optional<Role> roleOpt = roleService.getRoleById(roleId);
        if (roleOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("projectError", "Vai trò không tồn tại!");
            return "redirect:/projects/" + projectId;
        }

        if (projectMemberService.existsByProjectIdAndUserId(projectId, userId)) {
            redirectAttributes.addFlashAttribute("projectError", "Người dùng đã là thành viên của project!");
            return "redirect:/projects/" + projectId;
        }

        ProjectMember projectMember = new ProjectMember();
        projectMember.setProjectId(projectId);
        projectMember.setUserId(userId);
        projectMember.setProject(projectOpt.get());
        projectMember.setUser(userOpt.get());
        projectMember.setRole(roleOpt.get());

        projectMemberService.createProjectMember(projectMember);
        redirectAttributes.addFlashAttribute("projectSuccess", "Thêm thành viên vào project thành công!");
        return "redirect:/projects/" + projectId;
    }

    @PostMapping("/projects/{projectId}/members/{userId}/remove")
    public String removeProjectMember(@PathVariable String projectId,
                                      @PathVariable String userId,
                                      RedirectAttributes redirectAttributes) {
        projectMemberService.deleteProjectMember(projectId, userId);
        redirectAttributes.addFlashAttribute("projectSuccess", "Đã xóa thành viên khỏi project!");
        return "redirect:/projects/" + projectId;
    }

    @PostMapping("/projects/{projectId}/tasks")
    public String createTaskInProject(@PathVariable String projectId,
                                      @RequestParam String title,
                                      @RequestParam(required = false) String description,
                                      @RequestParam(defaultValue = "Todo") String status,
                                      @RequestParam(defaultValue = "Normal") String priority,
                                      @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDate,
                                      RedirectAttributes redirectAttributes) {
        Optional<Project> projectOpt = projectService.getProjectById(projectId);
        if (projectOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("projectError", "Project không tồn tại!");
            return "redirect:/projects";
        }

        if (title == null || title.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("projectError", "Tiêu đề task không được để trống!");
            return "redirect:/projects/" + projectId;
        }

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Optional<User> creatorOpt = userService.getUserByEmail(auth.getName());
        if (creatorOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("projectError", "Không tìm thấy thông tin người tạo task!");
            return "redirect:/projects/" + projectId;
        }

        Task task = new Task();
        task.setTaskId("TK" + System.currentTimeMillis());
        task.setProject(projectOpt.get());
        task.setTitle(title.trim());
        task.setDescription(description);
        task.setStatus(status);
        task.setPriority(priority);
        task.setDueDate(dueDate);
        task.setCreatedBy(creatorOpt.get());
        task.setCreatedAt(LocalDateTime.now());

        taskService.createTask(task);
        redirectAttributes.addFlashAttribute("projectSuccess", "Đã tạo task mới cho project!");
        return "redirect:/projects/" + projectId;
    }
}

