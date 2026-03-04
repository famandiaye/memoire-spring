package com.agrisenegal.agrisenegal_api.auth.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Entité de liaison pour la liste de souhaits (Wishlist).
 * CORRECTION FINALE DDL : Assure la compatibilité des clés étrangères MySQL (INT et BIGINT).
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "wishlist_item")
@IdClass(WishlistItem.WishlistItemId.class)
public class WishlistItem {

    // --- Clé Composite ---
    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "acheteur_id",
            nullable = false,
            referencedColumnName = "id",
            // TRÈS IMPORTANT : Doit correspondre exactement au type du PK de _user (INT)
            columnDefinition = "int not null"
    )
    private User acheteur;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "produit_id",
            nullable = false,
            referencedColumnName = "id",
            // TRÈS IMPORTANT : Doit correspondre exactement au type du PK de produits (BIGINT)
            columnDefinition = "bigint not null"
    )
    private Produit produit;
    // ---------------------

    private LocalDateTime dateAjout = LocalDateTime.now();

    /**
     * Classe interne pour la clé composite (ID Acheteur: Integer, ID Produit: Long).
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WishlistItemId implements Serializable {
        private Integer acheteur;
        private Long produit;
    }
}