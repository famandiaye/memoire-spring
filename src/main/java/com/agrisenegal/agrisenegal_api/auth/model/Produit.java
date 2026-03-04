package com.agrisenegal.agrisenegal_api.auth.model;

import com.agrisenegal.agrisenegal_api.auth.model.Categorie;
import com.agrisenegal.agrisenegal_api.auth.model.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal; // IMPORTANT

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "produits")
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String description;

    // Champs pour le prix et la quantité
    private BigDecimal prix;
    private Integer quantiteDisponible;

    // --- RELATION 1: VERS LE PRODUCTEUR (User) ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producteur_id", nullable = false)
    private User producteur;

    // --- RELATION 2: VERS LA CATÉGORIE ---
    // C'est ce qui crée la colonne de clé étrangère (ex: categorie_id) dans la table 'produits'.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categorie_id", nullable = false)
    private Categorie categorie;
}