package com.agrisenegal.agrisenegal_api.auth.model;

 // <-- NOUVEL IMPORT !
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // L'adresse de livraison manquante dans la version précédente
    private String adresseLivraison; // <-- AJOUTÉ

    // --- CORRECTION CLÉ ICI : UTILISATION DE 'User' ---
    @ManyToOne
    @JoinColumn(name = "acheteur_id")
    private User acheteur;

    private LocalDateTime dateCommande;

    @Enumerated(EnumType.STRING)
    private StatutCommande statut;

    private BigDecimal montantTotal;

    // CHANGEMENT DE NOM : de 'lignesCommande' à 'lignesDeCommande'
    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneCommande> lignesDeCommande = new ArrayList<>(); // <-- CORRIGÉ

    public enum StatutCommande {
        EN_COURS_DE_TRAITEMENT,
        VALIDE,
        EN_ATTENTE_VALIDATION,
        LIVRE,
        ANNULEE
    }
}

