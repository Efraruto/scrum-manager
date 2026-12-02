package com.example.demo.services;

import com.example.demo.entites.SprintBacklog;
import com.example.demo.entites.Task;
import com.example.demo.repositories.SprintBacklogRepository;
import com.example.demo.repositories.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SprintBacklogServiceTest {

    @Mock
    private SprintBacklogRepository sprintBacklogRepository;

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private SprintBacklogService sprintBacklogService;

    @Test
    void shouldCreateSprintBacklog() {
        when(sprintBacklogRepository.findAll()).thenReturn(new ArrayList<>());
        when(sprintBacklogRepository.save(any(SprintBacklog.class))).thenAnswer(invocation -> invocation.getArgument(0));

        SprintBacklog result = sprintBacklogService.createSprintBacklog();

        assertEquals("Sprint Backlog 1", result.getNom());
    }

    @Test
    void shouldAddTaskToSprintBacklog() {
        SprintBacklog sb = new SprintBacklog();
        sb.setId(1L);

        Task task = new Task();
        task.setId(5L);

        when(taskRepository.findById(5L)).thenReturn(Optional.of(task));
        when(sprintBacklogRepository.findById(1L)).thenReturn(Optional.of(sb));
        when(sprintBacklogRepository.save(sb)).thenReturn(sb);

        sprintBacklogService.addTaskToSprintBacklog(5L, 1L);

        assertEquals(sb, task.getSprintBacklog());
    }
}