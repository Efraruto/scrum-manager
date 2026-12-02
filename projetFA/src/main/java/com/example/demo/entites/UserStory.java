package com.example.demo.entites;

import com.example.demo.enums.Priorite;
import com.example.demo.enums.Statut;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class UserStory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public void defineTitre(String qui, String quoi, String pourquoi) {
        this.titre = String.format("En tant que %s, je veux %s afin de %s.", qui, quoi, pourquoi);
    }


    private String titre;
    @Enumerated(EnumType.STRING)
    private Priorite priorite;
    @Enumerated(EnumType.STRING)
    private Statut statut;
    private String critereAcceptance;

    @ManyToOne
    @JsonIgnore
    private ProductBacklog productBacklog;
    @ManyToOne
    @JsonIgnore
    private Epic epic;
    @ManyToOne
    @JsonIgnore
    private SprintBacklog sprintBacklog;
}
