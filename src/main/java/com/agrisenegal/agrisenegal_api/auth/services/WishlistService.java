package com.agrisenegal.agrisenegal_api.auth.services;

import com.agrisenegal.agrisenegal_api.auth.Repository.WishlistItemRepository;
import com.agrisenegal.agrisenegal_api.auth.Repository.ProduitRepository;
import com.agrisenegal.agrisenegal_api.auth.Repository.UserRepository;
import com.agrisenegal.agrisenegal_api.auth.model.Produit;
import com.agrisenegal.agrisenegal_api.auth.model.User;
import com.agrisenegal.agrisenegal_api.auth.model.WishlistItem;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WishlistService {

    private final WishlistItemRepository wishlistItemRepository;
    private final UserRepository userRepository;
    private final ProduitRepository produitRepository;

    /**
     * Récupère toute la liste de souhaits d'un acheteur.
     */
    public List<WishlistItem> getWishlistByAcheteur(Long acheteurId) {
        return wishlistItemRepository.findByAcheteurId(acheteurId);
    }

    /**
     * Ajoute un produit à la liste de souhaits de l'acheteur.
     */
    @Transactional
    public WishlistItem addProduitToWishlist(Long acheteurId, Long produitId) {
        // 1. Conversion Long -> Integer pour UserRepository
        User acheteur = (User) userRepository.findById(acheteurId.intValue())
                .orElseThrow(() -> new EntityNotFoundException("Acheteur non trouvé avec l'ID: " + acheteurId));

        // 2. Conversion Long -> Integer pour ProduitRepository (RÉSOUD l'erreur de type)
        Produit produit = produitRepository.findById(produitId.intValue())
                .orElseThrow(() -> new EntityNotFoundException("Produit non trouvé avec l'ID: " + produitId));

        // 3. Vérification de la duplication
        if (wishlistItemRepository.findByAcheteurIdAndProduitId(acheteurId, produitId).isPresent()) {
            throw new IllegalArgumentException("Ce produit est déjà dans la liste de souhaits de l'acheteur.");
        }

        // 4. Création et sauvegarde de l'élément
        WishlistItem item = new WishlistItem();
        item.setAcheteur(acheteur);
        item.setProduit(produit);

        return wishlistItemRepository.save(item);
    }

    /**
     * Supprime un produit de la liste de souhaits de l'acheteur.
     */
    public void removeProduitFromWishlist(Long acheteurId, Long produitId) {
        // Création de l'ID composite: Integer (acheteur) et Long (produit)
        WishlistItem.WishlistItemId id = new WishlistItem.WishlistItemId(acheteurId.intValue(), produitId);

        if (!wishlistItemRepository.existsById(id)) {
            throw new EntityNotFoundException("Produit non trouvé dans la liste de souhaits de cet acheteur.");
        }

        wishlistItemRepository.deleteById(id);
    }
}