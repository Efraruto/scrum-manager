package com.example.demo.services;

import com.example.demo.exceptions.NotFoundException;
import com.example.demo.entites.Epic;
import com.example.demo.entites.UserStory;
import com.example.demo.enums.Statut;
import com.example.demo.repositories.EpicRepository;
import com.example.demo.repositories.UserStoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional
public class UserStoryService {
    private final UserStoryRepository userStoryRepository;
    private final EpicRepository epicRepository;

    public UserStory createUserStory(UserStory userStory){
        return userStoryRepository.save(userStory);
    }
    public List<UserStory> getAll(){
        return userStoryRepository.findAll();
    }
    public UserStory getById(Long id) {
        return userStoryRepository.findById(id).orElseThrow(()-> new NotFoundException("UserStory with id " + id + " not found"));
    }
    public UserStory updateUserStory(UserStory newUserStory, Long id) {
        UserStory userStory=userStoryRepository.findById(id).orElseThrow(()-> new NotFoundException("UserStory with id "+id+" not found"));
        userStory.setTitre(newUserStory.getTitre());
        userStory.setPriorite(newUserStory.getPriorite());
        userStory.setStatut(newUserStory.getStatut());
        return userStoryRepository.save(userStory);
    }

    public void deleteUserStory(Long id) {
        userStoryRepository.deleteById(id);
    }

    public UserStory addUserStoryToEpic(Long userStoryId, Long epicId) {
        UserStory userStory = userStoryRepository.findById(userStoryId).orElseThrow(() -> new NotFoundException("UserStory with id " + userStoryId + " not found"));
        Epic epic = epicRepository.findById(epicId).orElseThrow(() -> new NotFoundException("Epic with id " + epicId + " not found"));
        userStory.setEpic(epic);
        return userStoryRepository.save(userStory);
    }

    public UserStory defineCritereAcceptance(Long userStoryId, String critereAcceptance) {
        UserStory userStory = userStoryRepository.findById(userStoryId).orElseThrow(() -> new NotFoundException("UserStory with id " + userStoryId + " not found"));
        userStory.setCritereAcceptance(critereAcceptance);
        return userStoryRepository.save(userStory);
    }

    public UserStory defineStatut(Long userStoryId, Statut statut) {
        UserStory userStory = userStoryRepository.findById(userStoryId).orElseThrow(() -> new NotFoundException("UserStory with id " + userStoryId + " not found"));
        userStory.setStatut(statut);
        return userStoryRepository.save(userStory);
    }
}
