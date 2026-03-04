
package com.agrisenegal.agrisenegal_api.auth.Repository;

import com.agrisenegal.agrisenegal_api.auth.model.LigneCommande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LigneCommandeRepository extends JpaRepository<LigneCommande, Long> {
    // Aucune méthode spécifique nécessaire pour l'instant.
}