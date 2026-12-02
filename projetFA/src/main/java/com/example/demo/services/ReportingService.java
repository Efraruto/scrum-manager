package com.example.demo.services;

import com.example.demo.dto.SprintReportDTO;
import com.example.demo.entites.SprintBacklog;
import com.example.demo.entites.Task;
import com.example.demo.enums.Statut;
import com.example.demo.repositories.SprintBacklogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportingService {

    private final SprintBacklogRepository sprintRepository;

    public List<SprintReportDTO> getSprintReports() {
        List<SprintBacklog> sprints = sprintRepository.findAll();

        List<SprintReportDTO> rapports = new ArrayList<>();

        for (SprintBacklog sprint : sprints) {

            List<Task> taches = sprint.getTasks();
            int total = 0;
            int terminees = 0;

            if (taches != null) {
                total = taches.size();

                for (Task t : taches) {
                    if (t.getStatut() == Statut.DONE) {
                        terminees++;
                    }
                }
            }

            int restantes = total - terminees;
            double pourcentage = 0.0;

            if (total > 0) {
                pourcentage = ((double) terminees / total) * 100;
            }

            SprintReportDTO rapport = SprintReportDTO.builder()
                    .sprintId(sprint.getId())
                    .nomSprint(sprint.getNom())
                    .totalTaches(total)
                    .tachesTerminees(terminees)
                    .tachesRestantes(restantes)
                    .pourcentage(pourcentage)
                    .build();

            rapports.add(rapport);
        }

        return rapports;
    }
}