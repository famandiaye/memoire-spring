package com.agrisenegal.agrisenegal_api.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO utilisé pour la connexion d'un utilisateur.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequest {

    // Email de l'utilisateur (utilisé comme nom d'utilisateur)
    private String email;

    // Mot de passe de l'utilisateur
    private String motDePasse;
}