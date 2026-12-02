package com.example.demo.dto;

import com.example.demo.enums.Priorite;
import com.example.demo.enums.Statut;
import lombok.Data;

@Data
public class UserStoryDTO {

    private String qui;
    private String quoi;
    private String pourquoi;

    private Priorite priorite;
    private Statut statut;
    private String critereAcceptance;
}
