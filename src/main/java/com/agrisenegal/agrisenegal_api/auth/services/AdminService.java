package com.agrisenegal.agrisenegal_api.auth.services;

import com.agrisenegal.agrisenegal_api.auth.Repository.UserRepository;
import com.agrisenegal.agrisenegal_api.auth.dto.Role;
import com.agrisenegal.agrisenegal_api.auth.dto.RoleUpdateRequest;
import com.agrisenegal.agrisenegal_api.auth.dto.UserValidationRequest;
import com.agrisenegal.agrisenegal_api.auth.model.User;
import com.agrisenegal.agrisenegal_api.auth.exception.ResourceNotFoundException; // Assurez-vous d'avoir cette exception

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;

    /**
     * Change manuellement le rôle d'un utilisateur par l'ADMIN.
     */
    public User updateUserRole(RoleUpdateRequest request) {
        User user = (User) userRepository.findById(Integer.parseInt(request.getUserId()))
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec ID: " + request.getUserId()));

        user.setRole(request.getNewRole());

        // Optionnel : Réinitialiser la demande de rôle si le rôle a été défini
        user.setRoleDemande(null);

        return userRepository.save(user);
    }

    /**
     * Récupère la liste des utilisateurs ayant une demande de rôle en attente (RoleDemande n'est pas null).
     */
    public List<User> getPendingRoleRequests() {
        // Dans votre modèle User, RoleDemande sera de type Role et sera null si aucune demande.
        // Puisque ce champ n'existe pas dans le UserRepository standard de Spring Data,
        // nous faisons une recherche sur tous les utilisateurs et filtrons.

        // NOTE: Si vous utilisez une méthode dans UserRepository comme findByRoleDemandeIsNotNull(),
        // remplacez le code ci-dessous par cette méthode pour optimiser.

        return userRepository.findAll().stream()
                .filter(user -> user.getRoleDemande() != null)
                .collect(Collectors.toList());
    }

    /**
     * Valide ou rejette la demande de rôle d'un utilisateur.
     */
    public User validateRoleRequest(UserValidationRequest request) {
        User user = (User) userRepository.findById(Integer.parseInt(String.valueOf(request.getUserId())))
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec ID: " + request.getUserId()));

        if (request.isApprove() && user.getRoleDemande() != null) {
            // 1. Approuver : Mettre à jour le rôle actuel avec le rôle demandé
            user.setRole(user.getRoleDemande());
        }

        // 2. Supprimer la demande de rôle (que ce soit approuvé ou rejeté)
        user.setRoleDemande(null);

        return userRepository.save(user);
    }
}