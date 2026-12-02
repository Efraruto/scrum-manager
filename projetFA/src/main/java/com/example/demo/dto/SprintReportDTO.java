package com.example.demo.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SprintReportDTO {
    private Long sprintId;
    private String nomSprint;
    private int totalTaches;
    private int tachesTerminees;
    private int tachesRestantes; // Ce qu'il reste à faire
    private double pourcentage;  // Avancement en %
}