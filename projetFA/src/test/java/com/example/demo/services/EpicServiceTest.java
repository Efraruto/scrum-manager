package com.example.demo.services;

import com.example.demo.entites.Epic;
import com.example.demo.repositories.EpicRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EpicServiceTest {

    @Mock
    private EpicRepository epicRepository;

    @InjectMocks
    private EpicService epicService;

    @Test
    void shouldCreateEpic() {
        Epic epic = new Epic();
        epic.setTitre("Nouvel Epic");

        when(epicRepository.save(any(Epic.class))).thenReturn(epic);

        Epic result = epicService.createEpic(epic);

        assertNotNull(result);
        assertEquals("Nouvel Epic", result.getTitre());
        verify(epicRepository, times(1)).save(epic);
    }

    @Test
    void shouldGetEpicById() {
        Epic epic = new Epic();
        epic.setId(1L);

        when(epicRepository.findById(1L)).thenReturn(Optional.of(epic));

        Epic result = epicService.getEpicById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void shouldGetAllEpics() {
        Epic e1 = new Epic();
        Epic e2 = new Epic();

        when(epicRepository.findAll()).thenReturn(Arrays.asList(e1, e2));

        List<Epic> result = epicService.getAllEpics();

        assertEquals(2, result.size());
    }

    @Test
    void shouldDeleteEpic() {
        doNothing().when(epicRepository).deleteById(1L);

        epicService.deleteEpic(1L);

        verify(epicRepository, times(1)).deleteById(1L);
    }
}