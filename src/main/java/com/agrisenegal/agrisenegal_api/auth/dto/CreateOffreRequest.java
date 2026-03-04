package com.agrisenegal.agrisenegal_api.auth.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

@Data // Gère les getters/setters
public class CreateOffreRequest {

    @NotBlank
    private String titre;

    @NotBlank
    private String descriptionOffre;

    @NotNull @Positive
    private Integer quantiteDisponible;

    @NotNull @Positive
    private Double prixParUnite;

    @NotBlank
    private String uniteMesure;

    @NotNull
    private LocalDate dateLimite; // Utilisation de LocalDate pour le format YYYY-MM-DD

    @NotNull
    private int produitId; // L'ID du produit associé
}