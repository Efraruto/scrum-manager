package com.example.demo.controllers;

import com.example.demo.dto.UserStoryDTO;
import com.example.demo.entites.UserStory;
import com.example.demo.enums.Statut;
import com.example.demo.services.UserStoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/userStories")
public class UserStoryController {
    private final UserStoryService userStoryService;

    @PostMapping
    public UserStory createUserStory(@RequestBody UserStoryDTO dto){

        UserStory userStory = new UserStory();

        userStory.defineTitre(dto.getQui(), dto.getQuoi(), dto.getPourquoi());

        userStory.setPriorite(dto.getPriorite());
        userStory.setStatut(dto.getStatut());
        userStory.setCritereAcceptance(dto.getCritereAcceptance());

        return userStoryService.createUserStory(userStory);
    }

    @GetMapping("/{id}")
    public UserStory getUserStoryById(@PathVariable Long id){
        return userStoryService.getById(id);
    }

    @GetMapping
    public List<UserStory> getAllUserStories(){
        return userStoryService.getAll();
    }

    @PutMapping("/{id}")
    public UserStory updateUserStory(@RequestBody UserStoryDTO newdto, @PathVariable Long id){
        UserStory newUserStory = new UserStory();

        newUserStory.defineTitre(newdto.getQui(), newdto.getQuoi(), newdto.getPourquoi());

        newUserStory.setPriorite(newdto.getPriorite());
        newUserStory.setStatut(newdto.getStatut());
        newUserStory.setCritereAcceptance(newdto.getCritereAcceptance());

        return userStoryService.updateUserStory(newUserStory, id);


    }

    @DeleteMapping("/{id}")
    public void deleteUserStory(@PathVariable Long id){
        userStoryService.deleteUserStory(id);
    }

    @PutMapping("/{userStoryId}/epic/{epicId}")
    public UserStory addUserStoryToEpic(@PathVariable Long userStoryId, @PathVariable Long epicId){
        return userStoryService.addUserStoryToEpic(userStoryId, epicId);
    }

    @PutMapping("/{userStoryId}/critereAcceptance")
    public UserStory defineCritereAcceptance(@PathVariable Long userStoryId, @RequestBody String critereAcceptance) {
        return userStoryService.defineCritereAcceptance(userStoryId, critereAcceptance);
    }

    @PutMapping("/{userStoryId}/statut")
    public UserStory defineStatut(@PathVariable Long userStoryId, @RequestBody Statut statut) {
        return userStoryService.defineStatut(userStoryId, statut);
    }
}
