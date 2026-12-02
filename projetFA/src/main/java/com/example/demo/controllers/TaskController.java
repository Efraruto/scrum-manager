package com.example.demo.controllers;

import com.example.demo.entites.Task;
import com.example.demo.enums.Statut;
import com.example.demo.services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    final private TaskService taskService;

 /*   @GetMapping
    public List<Task> getAllTasks() {
        return List.of(new Task(1L, "Tâche Exemple", "Ceci est une tâche exemple.", null, null,null),
        new Task(2L, "Deuxième Tâche", "Ceci est la deuxième tâche exemple.", null, null,null));
    }*/

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    @PostMapping("/{taskId}/userStory/{userStoryId}")
    public Task addTaskToUserStory(@PathVariable Long taskId, @PathVariable Long userStoryId) {
        return taskService.addTaskToUserStory(taskId, userStoryId);
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @PutMapping("/{id}/userStory/{userStoryId}")
    public Task updateTaskFromUserStory(@RequestBody Task newTask, @PathVariable Long id, @PathVariable Long userStoryId) {
        return taskService.updateTaskFromUserStory(newTask, id, userStoryId);
    }

    @DeleteMapping("/{id}/userStory/{userStoryId}")
    public void deleteTaskFromUserStory(@PathVariable Long id, @PathVariable Long userStoryId) {
        taskService.deleteTaskFromUserStory(id, userStoryId);
    }

    @PutMapping("/{taskId}/statut")
    public Task defineTaskStatus(@PathVariable Long taskId, @RequestBody Statut statut) {
        return taskService.defineTaskStatus(taskId, statut);
    }
}
