package com.agrisenegal.agrisenegal_api.auth.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Data Transfer Object (DTO) utilisé pour formater la réponse d'un Produit.
 * Expose uniquement les informations nécessaires et non sensibles au client.
 */
@Data
@Builder
public class ProduitResponseDto {
    private Long id;
    private String nom;
    private String description;
    private BigDecimal prix;
    private Integer quantiteDisponible;

    // Informations simplifiées du producteur
    private Long producteurId;
    private String nomProducteur;

    // Informations simplifiées de la catégorie
    private Long categorieId;
    private String nomCategorie;

    // Ajoutez d'autres champs nécessaires, comme la date
    private LocalDateTime dateCreation;
}