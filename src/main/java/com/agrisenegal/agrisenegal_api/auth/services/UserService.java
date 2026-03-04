package com.agrisenegal.agrisenegal_api.auth.services;

import com.agrisenegal.agrisenegal_api.auth.dto.UserUpdateDto;
import com.agrisenegal.agrisenegal_api.auth.exception.ResourceNotFoundException;
import com.agrisenegal.agrisenegal_api.auth.model.User;

import com.agrisenegal.agrisenegal_api.auth.Repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    /**
     * Crée un nouvel utilisateur. Le mot de passe n'est PAS ENCODÉ (version sans sécurité).
     */
    public User createUser(User user) {
        // ATTENTION : Le mot de passe est stocké en clair !
        return userRepository.save(user);
    }

    /**
     * Trouve un utilisateur par ID ou lance une exception 404.
     * C'est cette méthode qui était manquante ou mal déclarée.
     */
    public User findUserById(Integer id) {
        return (User) userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'ID: " + id));
    }

    /**
     * Liste tous les utilisateurs.
     */
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Met à jour un utilisateur existant.
     */
    public User updateUser(Integer id, User userDetails) {
        User user = findUserById(id);

        user.setPrenom(userDetails.getPrenom());
        user.setNom(userDetails.getNom());
        user.setEmail(userDetails.getEmail());
        user.setRole(userDetails.getRole());
        user.setNumeroTelephone(userDetails.getNumeroTelephone());

        // Si un nouveau mot de passe est fourni, il est stocké en clair
        if (userDetails.getMotDePasse() != null && !userDetails.getMotDePasse().isEmpty()) {
            user.setMotDePasse(userDetails.getMotDePasse());
        }

        return userRepository.save(user);
    }

    /**
     * MÉTHODE AJOUTÉE: Met à jour les informations d'un utilisateur par un ADMIN.
     * Mise à jour du rôle et de l'état du compte (isActif).
     */
    @Transactional
    public User updateUserByAdmin(Integer id, UserUpdateDto updateDto) {
        User user = findUserById(id);

        // Mise à jour du rôle par l'Admin
        if (updateDto.getRole() != null) {
            user.setRole(updateDto.getRole());
            // Si vous avez un champ 'roleDemande', décommentez la ligne ci-dessous :
            // user.setRoleDemande(null);
        }

        // Mise à jour de l'état du compte (isEnabled dans le DTO correspond à isActif dans l'entité)
        if (updateDto.getIsEnabled() != null) {
            // setActif() est le setter de Lombok pour le champ boolean isActif
            user.setActif(updateDto.getIsEnabled());
        }

        return userRepository.save(user);
    }



    /**
     * Supprime un utilisateur par ID.
     */
    public void deleteUser(Integer id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Utilisateur non trouvé avec l'ID: " + id);
        }
        userRepository.deleteById(id);
    }
}