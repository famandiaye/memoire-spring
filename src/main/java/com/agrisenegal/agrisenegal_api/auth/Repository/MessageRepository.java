package com.agrisenegal.agrisenegal_api.auth.Repository;

import com.agrisenegal.agrisenegal_api.auth.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    // Aucune méthode spécifique nécessaire pour l'instant, JpaRepository suffit.
}