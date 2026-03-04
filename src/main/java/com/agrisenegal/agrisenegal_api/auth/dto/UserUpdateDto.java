package com.agrisenegal.agrisenegal_api.auth.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * DTO utilisé par l'administrateur pour mettre à jour les informations d'un utilisateur.
 * Contient des champs optionnels comme le rôle (ACHETEUR, VENDEUR, ADMIN) et l'état du compte.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateDto {

    // Le nouveau rôle souhaité (ACHETEUR, VENDEUR, ADMIN)
    private Role role;

    // L'état du compte (activé ou désactivé)
    private Boolean isEnabled;
}