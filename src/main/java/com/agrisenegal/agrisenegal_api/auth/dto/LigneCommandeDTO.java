package com.agrisenegal.agrisenegal_api.auth.dto; // Assurez-vous que le package est correct

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LigneCommandeDTO {

    // L'ID du produit pour lequel on passe commande
    @NotNull(message = "L'ID du produit est requis.")
    private Integer produitId; // <-- IMPORTANT : ID du produit, pas l'objet Produit

    // La quantité demandée
    @NotNull(message = "La quantité est requise.")
    @Min(value = 1, message = "La quantité doit être au moins de 1.")
    private Integer quantite;
}