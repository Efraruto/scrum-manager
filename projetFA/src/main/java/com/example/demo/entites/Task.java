package com.example.demo.entites;

import com.example.demo.enums.Statut;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    @Enumerated(EnumType.STRING)
    private Statut statut;

    @ManyToOne
    @JsonIgnore
    private UserStory userStory;
    @ManyToOne
    @JsonIgnore
    private SprintBacklog sprintBacklog;
}
