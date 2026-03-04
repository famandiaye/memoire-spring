package com.agrisenegal.agrisenegal_api.auth.model;

import com.agrisenegal.agrisenegal_api.auth.dto.TypeProduit;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "categories")
public class Categorie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // CORRECTION : Nous mappons le champ 'nom' de Java à la colonne 'name' de la DB,
    // car la colonne 'name' est celle qui est NOT NULL dans votre table MySQL.
    @Column(name = "name", nullable = false)
    private String nom;

    // Nous incluons et initialisons les autres colonnes NOT NULL trouvées dans la DB
    // ('description' et 'icon_path') pour éviter que MySQL ne rejette l'insertion.
    @Column(name = "description")
    @Builder.Default
    private String description = "";

    @Column(name = "icon_path")
    @Builder.Default
    private String iconPath = "";

    @Enumerated(EnumType.STRING)
    private TypeProduit  typeProduit;
}