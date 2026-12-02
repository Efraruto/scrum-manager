package com.example.demo.services;

import com.example.demo.entites.UserStory;
import com.example.demo.enums.Priorite;
import com.example.demo.repositories.UserStoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserStoryServiceTest {

    @Mock
    private UserStoryRepository repository;

    @InjectMocks
    private UserStoryService service;

    @Test
    void shouldCreateUserStory() {
        // On prépare une story basique
        UserStory story = new UserStory();
        story.setTitre("Story de test");
        story.setPriorite(Priorite.MUST_HAVE);

        // On dit au mock de renvoyer la story quand on l'enregistre
        when(repository.save(any(UserStory.class))).thenReturn(story);

        // On appelle le service
        UserStory result = service.createUserStory(story);

        // Vérifications simples
        assertNotNull(result);
        assertEquals("Story de test", result.getTitre());

        // On vérifie que le save a bien été appelé une fois
        verify(repository, times(1)).save(any(UserStory.class));
    }

    @Test
    void shouldReturnAllStories() {
        // On simule une liste de 2 stories dans la base
        when(repository.findAll()).thenReturn(Arrays.asList(new UserStory(), new UserStory()));

        // On appelle le service
        List<UserStory> list = service.getAll();

        // On vérifie qu'on récupère bien 2 éléments
        assertEquals(2, list.size());
    }
}