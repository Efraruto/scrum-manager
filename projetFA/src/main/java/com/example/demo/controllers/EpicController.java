package com.example.demo.controllers;

import com.example.demo.entites.Epic;
import com.example.demo.services.EpicService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/epics")
@RequiredArgsConstructor
public class EpicController {

    private final EpicService epicService;

    @PostMapping
    public Epic createEpic(@RequestBody Epic epic) {
        return epicService.createEpic(epic);
    }

    @GetMapping("/{id}")
    public Epic getEpicById(@PathVariable Long id) {
        return epicService.getEpicById(id);
    }
    @GetMapping
    public List<Epic> getAllEpics() {
        return epicService.getAllEpics();
    }
    @PutMapping("/{id}")
    public Epic updateEpic(@RequestBody Epic newEpic, @PathVariable Long id) {
    return epicService.updateEpic(newEpic, id);
    }
    @DeleteMapping("/{id}")
    public void deleteEpic(@PathVariable Long id) {
        epicService.deleteEpic(id);
    }

    @GetMapping("/{epicId}/userStories")
    public List<com.example.demo.entites.UserStory> getUserStoriesByEpicId(@PathVariable Long epicId) {
        return epicService.getUserStoriesByEpicId(epicId);
    }
}
