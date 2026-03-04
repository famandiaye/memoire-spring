package com.agrisenegal.agrisenegal_api.auth.controllers;

import com.agrisenegal.agrisenegal_api.auth.model.WishlistItem;
import com.agrisenegal.agrisenegal_api.auth.services.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize; // Importation nécessaire
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    /**
     * Ajoute un produit à la liste de souhaits de l'acheteur.
     * URL: POST /api/v1/wishlist/{acheteurId}/produit
     */
    @PostMapping("/{acheteurId}/produit")
    @PreAuthorize("hasAuthority('ROLE_ACHETEUR')") // <-- L'autorisation est ici
    public ResponseEntity<WishlistItem> addProduitToWishlist(
            @PathVariable Long acheteurId,
            @RequestBody Map<String, Long> payload) {

        Long produitId = payload.get("produitId");
        if (produitId == null) {
            return ResponseEntity.badRequest().body(null);
        }

        WishlistItem newItem = wishlistService.addProduitToWishlist(acheteurId, produitId);
        return ResponseEntity.status(201).body(newItem);
    }

    /**
     * Récupère la liste de souhaits d'un acheteur spécifique.
     * URL: GET /api/v1/wishlist/{acheteurId}
     */
    @GetMapping("/{acheteurId}")
    @PreAuthorize("hasAuthority('ROLE_ACHETEUR')") // <-- L'autorisation est ici
    public ResponseEntity<List<WishlistItem>> getWishlist(@PathVariable Long acheteurId) {
        List<WishlistItem> wishlist = wishlistService.getWishlistByAcheteur(acheteurId);
        return ResponseEntity.ok(wishlist);
    }

    /**
     * Supprime un produit de la liste de souhaits.
     * URL: DELETE /api/v1/wishlist/{acheteurId}/produit/{produitId}
     */
    @DeleteMapping("/{acheteurId}/produit/{produitId}")
    @PreAuthorize("hasAuthority('ROLE_ACHETEUR')") // <-- L'autorisation est ici
    public ResponseEntity<Void> removeProduitFromWishlist(
            @PathVariable Long acheteurId,
            @PathVariable Long produitId) {

        wishlistService.removeProduitFromWishlist(acheteurId, produitId);
        return ResponseEntity.noContent().build();
    }
}