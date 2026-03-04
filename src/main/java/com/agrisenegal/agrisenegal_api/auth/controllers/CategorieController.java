package com.agrisenegal.agrisenegal_api.auth.controllers;


import com.agrisenegal.agrisenegal_api.auth.Repository.CategorieRepository;
import com.agrisenegal.agrisenegal_api.auth.dto.CategorieDto;
import com.agrisenegal.agrisenegal_api.auth.model.Categorie;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.annotation.security.RolesAllowed; // <-- NOUVEL IMPORT

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategorieController {

    private final CategorieRepository categorieRepository;

    @GetMapping
    public ResponseEntity<List<Categorie>> getAllCategories() {
        return ResponseEntity.ok(categorieRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categorie> getCategorieById(@PathVariable Long id) {
        return categorieRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crée une nouvelle catégorie.
     * Cette méthode est protégée et n'est accessible qu'aux utilisateurs ayant le rôle ROLE_ADMIN.
     */
    @PostMapping
    @RolesAllowed("ROLE_ADMIN") // <-- Remplacement de @PreAuthorize
    public ResponseEntity<Categorie> createCategorie(@RequestBody CategorieDto categorieDto) {

        // Validation basique (peut être améliorée avec @Valid et un service)
        if (categorieDto.getNom() == null || categorieDto.getNom().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Categorie categorie = Categorie.builder()
                .nom(categorieDto.getNom())
                .build();

        Categorie newCategorie = categorieRepository.save(categorie);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCategorie);
    }

    /**
     * Met à jour une catégorie existante.
     * Cette méthode est protégée et n'est accessible qu'aux utilisateurs ayant le rôle ROLE_ADMIN.
     */
    @PutMapping("/{id}")
    @RolesAllowed("ROLE_ADMIN") // <-- Remplacement de @PreAuthorize
    public ResponseEntity<Categorie> updateCategorie(@PathVariable Long id, @RequestBody CategorieDto categorieDto) {
        return categorieRepository.findById(id)
                .map(existingCategorie -> {
                    if (categorieDto.getNom() != null && !categorieDto.getNom().trim().isEmpty()) {
                        existingCategorie.setNom(categorieDto.getNom());
                    }
                    // Ajoutez ici d'autres champs si nécessaire
                    Categorie updatedCategorie = categorieRepository.save(existingCategorie);
                    return ResponseEntity.ok(updatedCategorie);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Supprime une catégorie.
     * Cette méthode est protégée et n'est accessible qu'aux utilisateurs ayant le rôle ROLE_ADMIN.
     */
    @DeleteMapping("/{id}")
    @RolesAllowed("ROLE_ADMIN") // <-- Remplacement de @PreAuthorize
    public ResponseEntity<Void> deleteCategorie(@PathVariable Long id) {
        if (!categorieRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        categorieRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }}