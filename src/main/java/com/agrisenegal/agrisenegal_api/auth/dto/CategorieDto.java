package com.agrisenegal.agrisenegal_api.auth.dto;

import lombok.Builder;
import lombok.Data;

// DTO utilisé pour la création et la modification de catégories
@Data
@Builder
public class CategorieDto {

    // Seul le nom est nécessaire pour les requêtes entrantes
    private String nom;
}