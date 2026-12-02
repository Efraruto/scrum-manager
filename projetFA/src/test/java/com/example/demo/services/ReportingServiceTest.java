package com.example.demo.services;

import com.example.demo.dto.SprintReportDTO;
import com.example.demo.entites.SprintBacklog;
import com.example.demo.entites.Task;
import com.example.demo.enums.Statut;
import com.example.demo.repositories.SprintBacklogRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ReportingServiceTest {

    @Mock
    private SprintBacklogRepository sprintRepository;

    @InjectMocks
    private ReportingService reportingService;

    @Test
    void shouldGetSprintReports() {
        SprintBacklog sprint = new SprintBacklog();
        sprint.setId(1L);
        sprint.setNom("Sprint Test");

        Task t1 = new Task();
        t1.setStatut(Statut.DONE);

        Task t2 = new Task();
        t2.setStatut(Statut.TO_DO);

        sprint.setTasks(Arrays.asList(t1, t2));

        when(sprintRepository.findAll()).thenReturn(Arrays.asList(sprint));

        List<SprintReportDTO> reports = reportingService.getSprintReports();

        assertEquals(1, reports.size());
        SprintReportDTO dto = reports.get(0);

        assertEquals(2, dto.getTotalTaches());
        assertEquals(1, dto.getTachesTerminees());
        assertEquals(50.0, dto.getPourcentage());
    }

    @Test
    void shouldHandleEmptySprint() {
        SprintBacklog sprint = new SprintBacklog();
        sprint.setTasks(new ArrayList<>());

        when(sprintRepository.findAll()).thenReturn(Arrays.asList(sprint));

        List<SprintReportDTO> reports = reportingService.getSprintReports();

        assertEquals(0.0, reports.get(0).getPourcentage());
    }
}