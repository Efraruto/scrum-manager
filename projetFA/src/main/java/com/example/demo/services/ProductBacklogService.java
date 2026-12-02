package com.example.demo.services;

import com.example.demo.exceptions.NotFoundException;
import com.example.demo.dto.UserStoryDTO;
import com.example.demo.entites.ProductBacklog;
import com.example.demo.entites.UserStory;
import com.example.demo.enums.Priorite;
import com.example.demo.repositories.ProductBacklogRepository;
import com.example.demo.repositories.UserStoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor


public class ProductBacklogService {
    private final ProductBacklogRepository productBacklogRepository;
    private final UserStoryRepository userStoryRepository;


    public ProductBacklog createProductBacklog(ProductBacklog productBacklog){
        return productBacklogRepository.save(productBacklog);
    }

    public List<ProductBacklog> getAllProductBacklogs(){
        return productBacklogRepository.findAll();
    }
    public ProductBacklog getProductBacklogById(Long id){
        return productBacklogRepository.findById(id).orElseThrow(()-> new NotFoundException("ProductBacklog with id " + id + " not found"));
    }

    public ProductBacklog updateProductBacklog(ProductBacklog newProductBacklog, Long id){
        ProductBacklog productBacklog=productBacklogRepository.findById(id).orElseThrow(()-> new NotFoundException("ProductBacklog with id " + id + " not found"));
        productBacklog.setNom(newProductBacklog.getNom());
        return productBacklogRepository.save(productBacklog);

    }
    public void deleteProductBacklog(Long id){
        productBacklogRepository.deleteById(id);
    }



    public void addUserStoryToProductBacklog(Long productBacklogId, Long userStoryId){
        ProductBacklog productBacklog = productBacklogRepository.findById(productBacklogId).orElseThrow(()-> new NotFoundException("ProductBacklog with id " + productBacklogId + " not found"));
        UserStory userStory = userStoryRepository.findById(userStoryId).orElseThrow(()-> new NotFoundException("UserStory with id " + userStoryId + " not found"));
        userStory.setProductBacklog(productBacklog);
        userStoryRepository.save(userStory);
    }

    public UserStory updateUserStoryFromProductBacklog(UserStoryDTO newUserStoryDTO, Long userStoryId, Long productBacklogId){
        ProductBacklog productBacklog = productBacklogRepository.findById(productBacklogId).orElseThrow(()-> new NotFoundException("ProductBacklog with id " + productBacklogId + " not found"));
        UserStory userStory = userStoryRepository.findById(userStoryId).orElseThrow(()-> new NotFoundException("UserStory with id " + userStoryId + " not found"));
        if (!productBacklog.getUserStories().contains(userStory)){
            throw new NotFoundException("UserStory with id " + userStoryId + " not found in ProductBacklog with id " + productBacklogId);
        }
        userStory.setTitre(newUserStoryDTO.getQui() + " " + newUserStoryDTO.getQuoi() + " " + newUserStoryDTO.getPourquoi());
        userStory.setPriorite(newUserStoryDTO.getPriorite());
        userStory.setStatut(newUserStoryDTO.getStatut());
        return userStoryRepository.save(userStory);

    }

    public void deleteUserStoryFromProductBacklog(Long productBacklogId, Long userStoryId){
        ProductBacklog productBacklog = productBacklogRepository.findById(productBacklogId).orElseThrow(()-> new NotFoundException("ProductBacklog with id " + productBacklogId + " not found"));
        UserStory userStory = userStoryRepository.findById(userStoryId).orElseThrow(()-> new NotFoundException("UserStory with id " + userStoryId + " not found"));
        if (!productBacklog.getUserStories().contains(userStory)){
            throw new NotFoundException("UserStory with id " + userStoryId + " not found in ProductBacklog with id " + productBacklogId);
        }
        productBacklog.getUserStories().remove(userStory);
        productBacklogRepository.save(productBacklog);
    }

    public UserStory defineUserStoryPriorityInProductBacklog(Long productBacklogId, Long userStoryId, Priorite priority) {
        ProductBacklog productBacklog = productBacklogRepository.findById(productBacklogId).orElseThrow(()-> new NotFoundException("ProductBacklog with id " + productBacklogId + " not found"));
        UserStory userStory = userStoryRepository.findById(userStoryId).orElseThrow(()-> new NotFoundException("UserStory with id " + userStoryId + " not found"));
        if (!productBacklog.getUserStories().contains(userStory)){
            throw new NotFoundException("UserStory with id " + userStoryId + " not found in ProductBacklog with id " + productBacklogId);
        }
        userStory.setPriorite(priority);
        return userStoryRepository.save(userStory);

    }
}
