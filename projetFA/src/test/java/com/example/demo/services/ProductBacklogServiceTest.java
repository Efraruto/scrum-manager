package com.example.demo.services;

import com.example.demo.entites.ProductBacklog;
import com.example.demo.entites.UserStory;
import com.example.demo.repositories.ProductBacklogRepository;
import com.example.demo.repositories.UserStoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductBacklogServiceTest {

    @Mock
    private ProductBacklogRepository productBacklogRepository;

    @Mock
    private UserStoryRepository userStoryRepository;

    @InjectMocks
    private ProductBacklogService productBacklogService;

    @Test
    void shouldCreateProductBacklog() {
        ProductBacklog pb = new ProductBacklog();
        pb.setNom("Projet A");

        when(productBacklogRepository.save(pb)).thenReturn(pb);

        ProductBacklog result = productBacklogService.createProductBacklog(pb);

        assertEquals("Projet A", result.getNom());
    }

    @Test
    void shouldAddUserStoryToProductBacklog() {
        ProductBacklog pb = new ProductBacklog();
        pb.setId(1L);

        UserStory us = new UserStory();
        us.setId(10L);

        when(productBacklogRepository.findById(1L)).thenReturn(Optional.of(pb));
        when(userStoryRepository.findById(10L)).thenReturn(Optional.of(us));
        when(userStoryRepository.save(us)).thenReturn(us);

        productBacklogService.addUserStoryToProductBacklog(1L, 10L);

        verify(userStoryRepository).save(us);
        assertEquals(pb, us.getProductBacklog());
    }
}