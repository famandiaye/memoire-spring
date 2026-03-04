package com.agrisenegal.agrisenegal_api.auth.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * DTO utilisé par l'ADMIN pour changer manuellement le rôle d'un utilisateur.
 * Ce DTO est requis par la méthode updateUserRole dans AuthService.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleUpdateRequest {

    // Fournit la méthode getUserId()
    private String userId;

    // Fournit la méthode getNewRole()
    private Role newRole;
}