package com.agrisenegal.agrisenegal_api.auth.services;

import com.agrisenegal.agrisenegal_api.auth.Repository.CommandeRepository;
import com.agrisenegal.agrisenegal_api.auth.Repository.ProduitRepository;
import com.agrisenegal.agrisenegal_api.auth.Repository.UserRepository;
import com.agrisenegal.agrisenegal_api.auth.dto.CommandeCreationDTO;
import com.agrisenegal.agrisenegal_api.auth.dto.CommandeCreationDTO.LigneCommandeDTO;
import com.agrisenegal.agrisenegal_api.auth.model.Commande;
import com.agrisenegal.agrisenegal_api.auth.model.LigneCommande;
import com.agrisenegal.agrisenegal_api.auth.model.Produit;
import com.agrisenegal.agrisenegal_api.auth.model.User;

import com.agrisenegal.agrisenegal_api.auth.model.Commande.StatutCommande;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * Service de gestion des commandes, fournissant les méthodes nécessaires au contrôleur.
 */
@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final UserRepository userRepository;
    private final ProduitRepository produitRepository;

    public CommandeService(CommandeRepository commandeRepository, UserRepository userRepository, ProduitRepository produitRepository) {
        this.commandeRepository = commandeRepository;
        this.userRepository = userRepository;
        this.produitRepository = produitRepository;
    }

    /**
     * Crée une nouvelle commande à partir des données DTO.
     * @param dto Le DTO contenant les détails de la commande.
     * @return La commande créée.
     * @throws EntityNotFoundException Si l'acheteur ou le produit n'est pas trouvé.
     * @throws IllegalArgumentException Si le stock est insuffisant ou si les données du DTO sont invalides.
     */
    @Transactional
    public Commande creerCommande(CommandeCreationDTO dto) {
        // 1. Récupération de l'acheteur (avec validation que l'ID n'est pas null)
        User acheteur = userRepository.findById(Objects.requireNonNull(dto.getAcheteurId(), "L'ID de l'acheteur ne peut pas être null."))
                .orElseThrow(() -> new EntityNotFoundException("Acheteur non trouvé avec l'ID: " + dto.getAcheteurId()));

        Commande nouvelleCommande = new Commande();
        nouvelleCommande.setAcheteur(acheteur);
        nouvelleCommande.setDateCommande(LocalDateTime.now());
        nouvelleCommande.setAdresseLivraison(dto.getAdresseLivraison());
        nouvelleCommande.setStatut(StatutCommande.EN_COURS_DE_TRAITEMENT);

        BigDecimal montantTotal = BigDecimal.ZERO;
        List<LigneCommande> lignesDeCommande = new ArrayList<>();
        List<Produit> produitsAMettreAJour = new ArrayList<>();

        // 2. Traitement des lignes de commande
        for (LigneCommandeDTO ligneDto : dto.getLignes()) {

            // VALIDATION CRITIQUE : Empêche le NullPointerException si le champ est manquant dans le JSON
            if (ligneDto.getProduitId() == null) {
                throw new IllegalArgumentException("L'ID du produit (produitId) ne peut pas être null pour une ligne de commande.");
            }
            if (ligneDto.getQuantite() == null || ligneDto.getQuantite() <= 0) {
                throw new IllegalArgumentException("La quantité commandée doit être spécifiée et supérieure à zéro.");
            }

            // Récupération du Produit: Utilise getProduitId() et la conversion Math.toIntExact()
            Produit produit = produitRepository.findById(Math.toIntExact(ligneDto.getProduitId()))
                    .orElseThrow(() -> new EntityNotFoundException("Produit non trouvé avec l'ID: " + ligneDto.getProduitId()));

            // VÉRIFICATION DE STOCK
            if (produit.getQuantiteDisponible() == null || produit.getQuantiteDisponible() < ligneDto.getQuantite()) {
                throw new IllegalArgumentException("Stock insuffisant pour le produit: " + produit.getNom());
            }

            LigneCommande ligne = new LigneCommande();
            ligne.setCommande(nouvelleCommande);
            ligne.setProduit(produit);
            ligne.setQuantite(ligneDto.getQuantite());

            // PRIX : utilise le prix du Produit
            BigDecimal prixUnitaire = produit.getPrix();
            ligne.setPrixUnitaireAchat(prixUnitaire);

            BigDecimal prixLigne = prixUnitaire.multiply(BigDecimal.valueOf(ligneDto.getQuantite()));
            montantTotal = montantTotal.add(prixLigne);

            lignesDeCommande.add(ligne);

            // MISE À JOUR DU STOCK (en mémoire)
            produit.setQuantiteDisponible(produit.getQuantiteDisponible() - ligneDto.getQuantite());
            produitsAMettreAJour.add(produit);
        }

        // 3. Finalisation et Sauvegarde
        nouvelleCommande.setMontantTotal(montantTotal);
        nouvelleCommande.setLignesDeCommande(lignesDeCommande);

        // Sauvegarde des produits mis à jour (stock) et de la commande
        produitRepository.saveAll(produitsAMettreAJour);
        return commandeRepository.save(nouvelleCommande);
    }

    /**
     * Récupère une commande par son ID.
     * @param id L'ID de la commande.
     * @return La Commande.
     * @throws EntityNotFoundException Si la commande n'est pas trouvée.
     */
    public Commande getCommandeParId(Long id) {
        return commandeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Commande non trouvée avec l'ID: " + id));
    }

    /**
     * Met à jour le statut d'une commande existante.
     * @param id L'ID de la commande.
     * @param nouveauStatut Le nouveau statut de la commande.
     * @return La commande mise à jour.
     * @throws EntityNotFoundException Si la commande n'est pas trouvée.
     */
    @Transactional
    public Commande mettreAJourStatut(Long id, StatutCommande nouveauStatut) {
        Commande commande = getCommandeParId(id); // Réutilise la méthode de récupération
        commande.setStatut(nouveauStatut);
        return commandeRepository.save(commande);
    }
}