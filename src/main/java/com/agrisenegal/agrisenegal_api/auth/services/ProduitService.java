package com.agrisenegal.agrisenegal_api.auth.services;

import com.agrisenegal.agrisenegal_api.auth.Repository.CategorieRepository;
import com.agrisenegal.agrisenegal_api.auth.Repository.ProduitRepository;
import com.agrisenegal.agrisenegal_api.auth.Repository.UserRepository;
import com.agrisenegal.agrisenegal_api.auth.dto.ProduitCreationDto;
import com.agrisenegal.agrisenegal_api.auth.dto.ProduitResponseDto;
import com.agrisenegal.agrisenegal_api.auth.model.Categorie;
import com.agrisenegal.agrisenegal_api.auth.model.Produit;
import com.agrisenegal.agrisenegal_api.auth.model.User;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProduitService {
    private final ProduitRepository produitRepository;
    private final UserRepository userRepository;
    private final CategorieRepository categorieRepository;

    /**
     * Méthode utilitaire pour mapper une Entité Produit vers un DTO de Réponse.
     */
    private ProduitResponseDto mapToResponseDto(Produit produit) {
        return ProduitResponseDto.builder()
                .id(Long.valueOf(produit.getId()))
                .nom(produit.getNom())
                .description(produit.getDescription())
                .prix(produit.getPrix())
                .quantiteDisponible(produit.getQuantiteDisponible())
                // Mappage des relations (avec getPrenom/getNom) :
                .producteurId(Long.valueOf(String.valueOf(produit.getProducteur().getId())))
                .nomProducteur(produit.getProducteur().getPrenom() + " " + produit.getProducteur().getNom())
                .categorieId(produit.getCategorie().getId())
                .nomCategorie(produit.getCategorie().getNom())
                .build();
    }

    /**
     * Récupère tous les produits et les convertit en DTOs de réponse.
     */
    public List<ProduitResponseDto> findAllProduits() {
        return produitRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Récupère la liste des produits pour une catégorie spécifique.
     * Appelle findByCategorieId() du Repository.
     */
    public List<ProduitResponseDto> findProduitsByCategorie(Long categorieId) {
        // 1. Vérifie si la catégorie existe (pour renvoyer une erreur 404 claire)
        categorieRepository.findById(categorieId)
                .orElseThrow(() -> new EntityNotFoundException("Catégorie non trouvée avec l'ID: " + categorieId));

        // 2. Récupère et mappe les produits
        return produitRepository.findByCategorieId(categorieId).stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }


    /**
     * Crée un nouveau produit.
     */
    public ProduitResponseDto createProduit(ProduitCreationDto dto) {

        // 1. Charger le Producteur (Conversion Long -> Integer pour le UserRepository)
        User producteur = (User) userRepository.findById(dto.getProducteurId().intValue())
                .orElseThrow(() -> new EntityNotFoundException("Producteur non trouvé avec l'ID: " + dto.getProducteurId()));

        // 2. Charger la Catégorie
        Categorie categorie = categorieRepository.findById(dto.getCategorieId())
                .orElseThrow(() -> new EntityNotFoundException("Catégorie non trouvée avec l'ID: " + dto.getCategorieId()));

        // 3. Création et Sauvegarde de l'entité Produit
        Produit produit = Produit.builder()
                .nom(dto.getNom())
                .description(dto.getDescription())
                .prix(dto.getPrix())
                .quantiteDisponible(dto.getQuantiteDisponible())
                .producteur(producteur)
                .categorie(categorie)
                .build();

        Produit savedProduit = produitRepository.save(produit);
        return mapToResponseDto(savedProduit);
    }

    /**
     * Met à jour un produit existant.
     */
    public ProduitResponseDto updateProduit(Long id, ProduitCreationDto dto) {

        // 1. Charger le produit existant (Conversion Long -> Integer pour le ProduitRepository)
        Produit produit = produitRepository.findById(id.intValue())
                .orElseThrow(() -> new EntityNotFoundException("Produit non trouvé avec l'ID: " + id));

        // Mise à jour des champs simples
        produit.setNom(dto.getNom());
        produit.setDescription(dto.getDescription());
        produit.setPrix(dto.getPrix());
        produit.setQuantiteDisponible(dto.getQuantiteDisponible());

        // 2. Mise à jour du Producteur
        if (!produit.getProducteur().getId().equals(dto.getProducteurId().intValue())) {
            User newProducteur = (User) userRepository.findById(dto.getProducteurId().intValue())
                    .orElseThrow(() -> new EntityNotFoundException("Nouveau Producteur non trouvé avec l'ID: " + dto.getProducteurId()));
            produit.setProducteur(newProducteur);
        }

        // 3. Mise à jour de la Catégorie
        if (!produit.getCategorie().getId().equals(dto.getCategorieId())) {
            Categorie newCategorie = categorieRepository.findById(dto.getCategorieId())
                    .orElseThrow(() -> new EntityNotFoundException("Nouvelle Catégorie non trouvée avec l'ID: " + dto.getCategorieId()));
            produit.setCategorie(newCategorie);
        }

        // Sauvegarde et mapping
        Produit updatedProduit = produitRepository.save(produit);
        return mapToResponseDto(updatedProduit);
    }

    /**
     * Supprime un produit par son ID (Long).
     */
    public void deleteProduit(Long id) {
        // Conversion Long -> Integer pour le ProduitRepository
        produitRepository.deleteById(id.intValue());
    }
}