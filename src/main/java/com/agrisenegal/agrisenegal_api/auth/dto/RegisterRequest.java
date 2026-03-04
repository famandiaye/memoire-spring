package com.agrisenegal.agrisenegal_api.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO utilisé pour l'inscription d'un nouvel utilisateur.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {

    private String prenom;
    private String nom;
    private String email;
    private String motDePasse;
    private String numeroTelephone;

    // Le rôle demandé est optionnel et sera ignoré si ADMIN dans l'AuthService.
    private Role roleDemande;
}