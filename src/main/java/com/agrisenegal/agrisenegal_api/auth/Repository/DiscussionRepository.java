package com.agrisenegal.agrisenegal_api.auth.Repository;

import com.agrisenegal.agrisenegal_api.auth.model.Discussion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DiscussionRepository extends JpaRepository<Discussion, Long> {
    /**
     * Recherche une discussion liée à un ID de commande spécifique.
     * @param commandeId ID de la Commande
     * @return Optional contenant la Discussion ou vide si elle n'existe pas.
     */
    Optional<Discussion> findByCommandeId(Long commandeId);
}