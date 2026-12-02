package com.example.demo.services;

import com.example.demo.entites.Task;
import com.example.demo.enums.Statut;
import com.example.demo.repositories.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void shouldCreateTask() {
        Task task = new Task();
        task.setTitre("Faire le backend");

        when(taskRepository.save(any(Task.class))).thenReturn(task);

        Task result = taskService.createTask(task);

        assertNotNull(result);
        assertEquals("Faire le backend", result.getTitre());
    }

    @Test
    void shouldThrowExceptionWhenTitleIsEmpty() {
        Task task = new Task();

        assertThrows(IllegalArgumentException.class, () -> {
            taskService.createTask(task);
        });
    }

    @Test
    void shouldDefineTaskStatus() {
        Task task = new Task();
        task.setId(1L);
        task.setStatut(Statut.TO_DO);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(task)).thenReturn(task);

        Task result = taskService.defineTaskStatus(1L, Statut.DONE);

        assertEquals(Statut.DONE, result.getStatut());
    }
}