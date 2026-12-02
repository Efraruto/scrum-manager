package com.example.demo.controllers;

import com.example.demo.entites.SprintBacklog;
import com.example.demo.entites.Task;
import com.example.demo.entites.UserStory;
import com.example.demo.enums.Statut;
import com.example.demo.services.SprintBacklogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sprintBacklogs")
public class SprintBacklogController {

    private final SprintBacklogService sprintBacklogService;

    @PostMapping
    public void createSprintBacklog(){
        sprintBacklogService.createSprintBacklog();
    }

    @GetMapping("/{id}")
    public SprintBacklog getSprintBacklogById(@PathVariable Long id){
        return sprintBacklogService.getSprintBacklogById(id);
    }
    @GetMapping
    public List<SprintBacklog> getAllSprintBacklogs(){
        return sprintBacklogService.getAllSprintBacklogs();
    }
    @PutMapping("/{id}")
    public SprintBacklog updateSprintBacklog(@RequestBody SprintBacklog newSprintBacklog, @PathVariable Long id) {
        return sprintBacklogService.updateSprintBacklog(newSprintBacklog, id);
    }
    @DeleteMapping("/{id}")
    public void deleteSprintBacklog(@PathVariable Long id) {
        sprintBacklogService.deleteSprintBacklog(id);
    }
    @PutMapping("/{sprintBacklogId}/productBacklog/{productBacklogId}")
    public SprintBacklog addUsFromPbToSprintBacklog(@PathVariable Long productBacklogId, @PathVariable Long sprintBacklogId){
        return sprintBacklogService.addUsFromPbToSprintBacklog(productBacklogId, sprintBacklogId);
    }
    @PutMapping("/{sprintBacklogId}/task/{taskId}")
    public SprintBacklog addTaskToSprintBacklog(@PathVariable Long taskId, @PathVariable Long sprintBacklogId){
        return sprintBacklogService.addTaskToSprintBacklog(taskId, sprintBacklogId);
    }
    @GetMapping("/{sprintBacklogId}/tasks")
    public List<Task> getAllTasksFromSprintBacklog(@PathVariable Long sprintBacklogId) {
        return sprintBacklogService.getAllTasksFromSprintBacklog(sprintBacklogId);
    }
    @GetMapping("/{sprintBacklogId}/tasks/{taskId}")
    public Task getTaskById(@PathVariable Long taskId, @PathVariable Long sprintBacklogId) {
        return sprintBacklogService.getTaskById(taskId, sprintBacklogId);
    }
    @PutMapping("/{sprintBacklogId}/tasks/{taskId}")
    public Task updateTaskFromSprintBacklog(@RequestBody Task newTask, @PathVariable Long taskId, @PathVariable Long sprintBacklogId) {
        return sprintBacklogService.updateTaskFromSprintBacklog(newTask, taskId, sprintBacklogId);
    }
    @DeleteMapping("/{sprintBacklogId}/tasks/{taskId}")
    public void deleteTaskFromSprintBacklog(@PathVariable Long taskId, @PathVariable Long sprintBacklogId) {
        sprintBacklogService.deleteTaskFromSprintBacklog(taskId, sprintBacklogId);
    }
    @PutMapping("/{sprintBacklogId}/tasks/{taskId}/statut")
    public Task defineTaskStatus(@PathVariable Long taskId, @PathVariable Long sprintBacklogId, @RequestBody Statut statut) {
        return sprintBacklogService.defineTaskStatusFromSprint(taskId, sprintBacklogId, statut);
    }
    @PutMapping("/{sprintBacklogId}/userStories/{userStoryId}/statut")
    public UserStory defineUserStoryStatus(@PathVariable Long userStoryId, @PathVariable Long sprintBacklogId, @RequestBody Statut statut) {
        return sprintBacklogService.defineUserStoryStatusFromSprint(userStoryId, sprintBacklogId, statut);
    }
    
}
