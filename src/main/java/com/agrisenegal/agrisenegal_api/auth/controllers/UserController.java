package com.agrisenegal.agrisenegal_api.auth.controllers;

import com.agrisenegal.agrisenegal_api.auth.dto.UserUpdateDto;
import com.agrisenegal.agrisenegal_api.auth.model.User;
import com.agrisenegal.agrisenegal_api.auth.services.UserService;
import com.agrisenegal.agrisenegal_api.auth.exception.ResourceNotFoundException; // Utilisation de l'exception définie dans le service
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur dédié à la gestion des utilisateurs par les administrateurs.
 * Toutes les routes nécessitent le rôle 'ADMIN'.
 * Les IDs sont de type Integer.
 */
@RestController
@RequestMapping("/api/v1/admin/users")
@RequiredArgsConstructor
// Sécurité : Seul l'ADMIN peut accéder à ce contrôleur
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

    private final UserService userService;

    /**
     * Liste tous les utilisateurs de la plateforme. (ADMIN)
     * URL: GET /api/v1/admin/users
     */
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.findAllUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * Récupère un utilisateur par son ID (Integer). (ADMIN)
     * URL: GET /api/v1/admin/users/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Integer id) {
        try {
            // findUserById dans le service lève l'exception si non trouvé
            User user = userService.findUserById(id);
            return ResponseEntity.ok(user);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Met à jour le rôle ou l'état d'un utilisateur (logique Admin).
     * Cette méthode suppose l'existence de updateUserByAdmin dans UserService.
     * URL: PUT /api/v1/admin/users/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Integer id, @RequestBody UserUpdateDto updateDto) {
        try {
            // Appel à la méthode spécifique Admin pour mettre à jour le rôle et l'activation
            User updatedUser = userService.updateUserByAdmin(id, updateDto);
            return ResponseEntity.ok(updatedUser);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Supprime un utilisateur par son ID (Integer). (ADMIN)
     * URL: DELETE /api/v1/admin/users/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}