package com.agrisenegal.agrisenegal_api.auth.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.List;

/**
 * Entité représentant un fil de discussion lié à une commande spécifique.
 * Ce fil permet la communication entre l'acheteur et le vendeur.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Discussion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Lien direct vers la Commande. Une commande = une discussion.
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commande_id", unique = true, nullable = false)
    private Commande commande;

    @CreationTimestamp
    private Instant dateCreation;

    // Liste des messages contenus dans cette discussion
    @OneToMany(mappedBy = "discussion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Message> messages;

    private Instant dateDernierMessage; // Pour trier facilement les discussions récentes
}