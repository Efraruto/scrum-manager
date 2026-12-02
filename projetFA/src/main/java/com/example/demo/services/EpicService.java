package com.example.demo.services;

import com.example.demo.exceptions.NotFoundException;
import com.example.demo.entites.Epic;
import com.example.demo.entites.UserStory;
import com.example.demo.repositories.EpicRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class EpicService {

    private final EpicRepository epicRepository;

    public Epic createEpic(Epic epic){
        return epicRepository.save(epic);
    }

    public Epic getEpicById(Long id){
        return epicRepository.findById(id).orElseThrow(()-> new NotFoundException("Epic with id " + id + " not found"));
    }
    public List<Epic> getAllEpics(){
        return epicRepository.findAll();
    }
    public Epic updateEpic(Epic newEpic, Long id){
        Epic epic=epicRepository.findById(id).orElseThrow(()-> new NotFoundException("Epic with id "+id+" not found"));
        epic.setTitre(newEpic.getTitre());
        epic.setDescription(newEpic.getDescription());
        return epicRepository.save(epic);
    }

    public void deleteEpic(Long id){
        epicRepository.deleteById(id);
    }
    public List<UserStory> getUserStoriesByEpicId(Long epicId){
        Epic epic=epicRepository.findById(epicId).orElseThrow(()-> new NotFoundException("Epic with id " + epicId + " not found"));
        return epic.getUserStories();
    }
}
