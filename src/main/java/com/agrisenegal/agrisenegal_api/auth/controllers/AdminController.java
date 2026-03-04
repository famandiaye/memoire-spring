package com.agrisenegal.agrisenegal_api.auth.controllers;

import com.agrisenegal.agrisenegal_api.auth.model.User;
import com.agrisenegal.agrisenegal_api.auth.dto.RoleUpdateRequest;
import com.agrisenegal.agrisenegal_api.auth.dto.UserValidationRequest;
import com.agrisenegal.agrisenegal_api.auth.services.AdminService; // Import du AdminService
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
// SÉCURITÉ : Assure que seul l'ADMIN avec le rôle 'ADMIN' a accès à ces endpoints
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    // Injection du AdminService (et non plus AuthService)
    private final AdminService adminService;

    // --- 1. Modification Manuelle (ADMIN peut changer n'importe quel rôle à tout moment) ---
    @PostMapping("/update-role")
    // Gère la requête pour changer manuellement le rôle d'un utilisateur
    public ResponseEntity<User> updateUserRole(@RequestBody RoleUpdateRequest request) {
        User updatedUser = adminService.updateUserRole(request);
        return ResponseEntity.ok(updatedUser);
    }

    // --- 2. Récupération des Demandes de Rôle en Attente ---

    @GetMapping("/pending-roles")
    // Récupère la liste des utilisateurs qui ont demandé un rôle (ex: Producteur)
    public ResponseEntity<List<User>> getPendingRoleRequests() {
        List<User> users = adminService.getPendingRoleRequests();
        return ResponseEntity.ok(users);
    }

    /**
     * Valide ou rejette une demande de rôle en attente.
     */
    @PostMapping("/approve-role-request")
    public ResponseEntity<User> approveRoleRequest(@RequestBody UserValidationRequest request) {
        // Valide (ou rejette) la demande et met à jour l'utilisateur
        User validatedUser = adminService.validateRoleRequest(request);
        return ResponseEntity.ok(validatedUser);
    }
}