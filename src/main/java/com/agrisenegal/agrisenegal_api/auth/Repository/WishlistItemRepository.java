package com.agrisenegal.agrisenegal_api.auth.Repository;

import com.agrisenegal.agrisenegal_api.auth.model.WishlistItem;
import com.agrisenegal.agrisenegal_api.auth.model.WishlistItem.WishlistItemId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WishlistItemRepository extends JpaRepository<WishlistItem, WishlistItemId> {

    /**
     * Récupère tous les articles de la liste de souhaits pour un acheteur donné.
     */
    List<WishlistItem> findByAcheteurId(Long acheteurId);

    /**
     * Vérifie si un produit spécifique est déjà dans la liste de souhaits d'un acheteur.
     */
    Optional<WishlistItem> findByAcheteurIdAndProduitId(Long acheteurId, Long produitId);
}