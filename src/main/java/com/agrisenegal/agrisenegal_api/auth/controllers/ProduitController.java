package com.agrisenegal.agrisenegal_api.auth.controllers;

import com.agrisenegal.agrisenegal_api.auth.dto.ProduitCreationDto;
import com.agrisenegal.agrisenegal_api.auth.dto.ProduitResponseDto;
import com.agrisenegal.agrisenegal_api.auth.services.ProduitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/produits")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitService produitService;

    /**
     * Récupère tous les produits.
     * Accessible à tous.
     */
    @GetMapping
    public ResponseEntity<List<ProduitResponseDto>> getAllProduits() {
        List<ProduitResponseDto> produits = produitService.findAllProduits();
        return ResponseEntity.ok(produits);
    }

    // NOUVEL ENDPOINT : Récupérer les produits par ID de catégorie
    /**
     * Récupère les produits d'une catégorie spécifique.
     * Accessible à tous.
     */
    @GetMapping("/categorie/{id}")
    public ResponseEntity<List<ProduitResponseDto>> getProduitsByCategorie(@PathVariable Long id) {
        List<ProduitResponseDto> produits = produitService.findProduitsByCategorie(id);
        return ResponseEntity.ok(produits);
    }


    /**
     * Crée un nouveau produit.
     * Accessible uniquement aux Producteurs et aux Administrateurs.
     */
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_PRODUCTEUR') or hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ProduitResponseDto> createProduit(@Valid @RequestBody ProduitCreationDto dto) {
        ProduitResponseDto savedProduit = produitService.createProduit(dto);
        return new ResponseEntity<>(savedProduit, HttpStatus.CREATED);
    }

    /**
     * Met à jour un produit existant.
     * Accessible uniquement aux Producteurs (pour leurs propres produits) et aux Administrateurs.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_PRODUCTEUR') or hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ProduitResponseDto> updateProduit(@PathVariable Long id, @Valid @RequestBody ProduitCreationDto dto) {
        ProduitResponseDto updatedProduit = produitService.updateProduit(id, dto);
        return ResponseEntity.ok(updatedProduit);
    }

    /**
     * Supprime un produit.
     * Accessible uniquement aux Producteurs (pour leurs propres produits) et aux Administrateurs.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_PRODUCTEUR') or hasAuthority('ROLE_ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduit(@PathVariable Long id) {
        produitService.deleteProduit(id);
    }
}