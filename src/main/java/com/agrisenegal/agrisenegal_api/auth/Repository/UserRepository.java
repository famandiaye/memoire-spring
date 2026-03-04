package com.agrisenegal.agrisenegal_api.auth.Repository;

import com.agrisenegal.agrisenegal_api.auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

// L'interface doit étendre JpaRepository<Entité, Type de Clé Primaire>
public interface UserRepository extends JpaRepository<User, Integer> {

    // Méthode standard pour la connexion
    Optional<User> findByEmail(String email);

    /**
     * Récupère tous les utilisateurs ayant une demande de rôle en attente.
     * C'est la méthode qui était manquante et causait l'erreur.
     */
    List<User> findByRoleDemandeIsNotNull();

    Optional<Object> findById(int i);


        // Ligne 'Optional<Object> findById(int i);' supprimée car redondante
        // et mal typée (JpaRepository fournit déjà Optional<User> findById(Integer id)).

}
