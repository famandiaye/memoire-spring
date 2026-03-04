package com.agrisenegal.agrisenegal_api.auth.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProduitCreationDto {
    private String nom;
    private String description;
    private BigDecimal prix;
    private Integer quantiteDisponible; // Attention au nom ici !
    private Long categorieId;
    private Long producteurId;
}