package com.example.taskmanager.controller;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.entity.Project;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.User;
import com.example.taskmanager.repository.ProjectRepository;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/projects/{projectId}/tasks")
public class TaskController {

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    ProjectRepository projectRepository;

    @Autowired
    UserRepository userRepository;

    private User getLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
    }

    private Project getAuthorizedProject(Long projectId) {
        Project project = projectRepository.findById(projectId).orElse(null);
        if (project == null || !project.getOwner().getId().equals(getLoggedInUser().getId())) {
            return null;
        }
        return project;
    }

    @GetMapping
    public ResponseEntity<?> getAllTasks(@PathVariable Long projectId) {
        Project project = getAuthorizedProject(projectId);
        if (project == null) return ResponseEntity.badRequest().body("Project not found or not authorized");
        
        return ResponseEntity.ok(taskRepository.findByProjectId(projectId));
    }

    @PostMapping
    public ResponseEntity<?> createTask(@PathVariable Long projectId, @Valid @RequestBody TaskRequest request) {
        Project project = getAuthorizedProject(projectId);
        if (project == null) return ResponseEntity.badRequest().body("Project not found or not authorized");

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .project(project)
                .build();
        return ResponseEntity.ok(taskRepository.save(task));
    }

    @PutMapping("/{taskId}/status")
    public ResponseEntity<?> updateTaskStatus(@PathVariable Long projectId, @PathVariable Long taskId, @RequestParam Task.Status status) {
        Project project = getAuthorizedProject(projectId);
        if (project == null) return ResponseEntity.badRequest().body("Project not found or not authorized");

        Task task = taskRepository.findById(taskId).orElse(null);
        if (task == null || !task.getProject().getId().equals(projectId)) {
             return ResponseEntity.badRequest().body("Task not found in this project");
        }

        task.setStatus(status);
        return ResponseEntity.ok(taskRepository.save(task));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<?> deleteTask(@PathVariable Long projectId, @PathVariable Long taskId) {
        Project project = getAuthorizedProject(projectId);
        if (project == null) return ResponseEntity.badRequest().body("Project not found or not authorized");

        Task task = taskRepository.findById(taskId).orElse(null);
        if (task == null || !task.getProject().getId().equals(projectId)) {
             return ResponseEntity.badRequest().body("Task not found in this project");
        }

        taskRepository.delete(task);
        return ResponseEntity.ok("Task deleted successfully");
    }
}
