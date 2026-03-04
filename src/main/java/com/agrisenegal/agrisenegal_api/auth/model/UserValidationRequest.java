package com.agrisenegal.agrisenegal_api.auth.model;

import lombok.Data;

/**
 * Utilisé par l'ADMIN pour valider/rejeter une demande de changement de rôle.
 */
@Data
public class UserValidationRequest {
    // Supposons que l'ID est un Integer, comme dans le DTO RoleUpdateRequest
    private Integer userId;

    // Changement : Nom plus clair pour le getter 'isApproved()'
    private boolean isApproved;
}