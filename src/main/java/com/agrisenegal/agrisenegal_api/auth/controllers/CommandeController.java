package com.agrisenegal.agrisenegal_api.auth.controllers;


import com.agrisenegal.agrisenegal_api.auth.dto.CommandeCreationDTO;
import com.agrisenegal.agrisenegal_api.auth.model.Commande;
import com.agrisenegal.agrisenegal_api.auth.services.CommandeService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    /**
     * POST /api/commandes
     * Crée une nouvelle commande après vérification des stocks.
     * @param dto Le DTO contenant les détails de la commande.
     * @return La Commande créée avec un statut HTTP 201.
     */
    @PostMapping
    public ResponseEntity<Commande> creerCommande(@Valid @RequestBody CommandeCreationDTO dto) {
        try {
            Commande commandeCreee = commandeService.creerCommande(dto);
            return new ResponseEntity<>(commandeCreee, HttpStatus.CREATED);
        } catch (EntityNotFoundException e) {
            // L'acheteur ou l'offre n'existe pas
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (IllegalArgumentException e) {
            // Stock insuffisant ou quantité non valide
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage(), e);
        }
    }

    /**
     * GET /api/commandes/{id}
     * Récupère les détails d'une commande spécifique.
     * @param id L'ID de la commande.
     * @return La Commande trouvée.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Commande> getCommande(@PathVariable Long id) {
        try {
            Commande commande = commandeService.getCommandeParId(id);
            return ResponseEntity.ok(commande);
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Commande non trouvée", e);
        }
    }

    /**
     * PUT /api/commandes/{id}/statut
     * Met à jour le statut de la commande (ex: CONFIRMEE, ANNULEE).
     * Le corps de la requête attend un JSON du type: {"statut": "ANNULEE"}
     * @param id L'ID de la commande.
     * @param statutPayload Le nouveau statut sous forme de chaîne.
     * @return La commande mise à jour.
     */
    @PutMapping("/{id}/statut")
    public ResponseEntity<Commande> mettreAJourStatut(
            @PathVariable Long id,
            @RequestBody Map<String, String> statutPayload) {

        String statutStr = statutPayload.get("statut");
        if (statutStr == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le champ 'statut' est manquant dans le corps de la requête.");
        }

        try {
            // Conversion de la chaîne en Enum
            Commande.StatutCommande nouveauStatut = Commande.StatutCommande.valueOf(statutStr.toUpperCase());
            Commande commandeMiseAJour = commandeService.mettreAJourStatut(id, nouveauStatut);
            return ResponseEntity.ok(commandeMiseAJour);
        } catch (IllegalArgumentException e) {
            // Le statut fourni n'est pas valide
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Statut de commande non valide: " + statutStr, e);
        } catch (EntityNotFoundException e) {
            // Commande non trouvée
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Commande non trouvée", e);
        }
    }
}