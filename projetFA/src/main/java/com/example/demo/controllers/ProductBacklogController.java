package com.example.demo.controllers;

import com.example.demo.dto.UserStoryDTO;
import com.example.demo.entites.ProductBacklog;
import com.example.demo.entites.UserStory;
import com.example.demo.enums.Priorite;
import com.example.demo.services.ProductBacklogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productBacklogs")
@RequiredArgsConstructor
public class ProductBacklogController {

    private final ProductBacklogService productBacklogService;

    @PostMapping
    public ProductBacklog createProductBacklog(@RequestBody ProductBacklog productBacklog) {
        return productBacklogService.createProductBacklog(productBacklog);
    }

    @GetMapping
    public List<ProductBacklog> getAllProductBacklogs() {
        return productBacklogService.getAllProductBacklogs();
    }
    @GetMapping("/{id}")
    public ProductBacklog getProductBacklogById(@PathVariable Long id) {
        return productBacklogService.getProductBacklogById(id);
    }

    @PutMapping("/{id}")
    public ProductBacklog updateProductBacklog(@RequestBody ProductBacklog newProductBacklog, @PathVariable Long id) {
        return productBacklogService.updateProductBacklog(newProductBacklog, id);
    }

    @DeleteMapping("/{id}")
    public void deleteProductBacklog(@PathVariable Long id) {
        productBacklogService.deleteProductBacklog(id);
    }

    @PostMapping("/{productBacklogId}/userStories/{userStoryId}")
    public void addUserStoryToProductBacklog(@PathVariable Long productBacklogId, @PathVariable Long userStoryId) {
        productBacklogService.addUserStoryToProductBacklog(productBacklogId, userStoryId);
    }

    @PutMapping("/{productBacklogId}/userStories/{userStoryId}")
    public UserStory updateUserStoryFromProductBacklog(@RequestBody UserStoryDTO newUserStoryDTO, @PathVariable Long productBacklogId, @PathVariable Long userStoryId) {
        return productBacklogService.updateUserStoryFromProductBacklog(newUserStoryDTO, userStoryId, productBacklogId);
    }

    @DeleteMapping("/{productBacklogId}/userStories/{userStoryId}")
    public void deleteUserStoryFromProductBacklog(@PathVariable Long productBacklogId, @PathVariable Long userStoryId) {
        productBacklogService.deleteUserStoryFromProductBacklog(productBacklogId, userStoryId);
    }

    @PutMapping("/{productBacklogId}/userStories/{userStoryId}/priority")
    public UserStory defineUserStoryPriorityInProductBacklog(@PathVariable Long productBacklogId, @PathVariable Long userStoryId, @RequestBody Priorite priority) {
        return productBacklogService.defineUserStoryPriorityInProductBacklog(productBacklogId, userStoryId, priority);
    }
}
