package com.agrisenegal.agrisenegal_api.auth.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

/**
 * DTO utilisé pour la création d'une nouvelle commande.
 * Il contient l'ID de l'acheteur, l'adresse de livraison et la liste des articles (lignes).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommandeCreationDTO {

    // ID de l'utilisateur qui passe la commande (Integer ou Long selon l'entité User)
    private Integer acheteurId;

    // Adresse de livraison de la commande
    private String adresseLivraison;

    // Liste des articles commandés
    private List<LigneCommandeDTO> lignes;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LigneCommandeDTO {
        // ID du Produit commandé (Utilisation de produitId, cohérent avec le service)
        private Long produitId;
        // Quantité désirée
        private Integer quantite;
    }
}