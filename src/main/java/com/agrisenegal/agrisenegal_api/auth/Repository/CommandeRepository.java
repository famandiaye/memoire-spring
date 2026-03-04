package com.agrisenegal.agrisenegal_api.auth.Repository;

import com.agrisenegal.agrisenegal_api.auth.model.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {

    // 1. Récupère toutes les commandes passées par un acheteur spécifique (via la relation 'acheteur' dans Commande)
    List<Commande> findByAcheteurId(Integer acheteurId);

    // 2. Requête native pour trouver les commandes qui contiennent AU MOINS UN produit du producteur donné.
    @Query("SELECT DISTINCT c FROM Commande c JOIN c.lignesDeCommande lc JOIN lc.produit p WHERE p.producteur.id = :producteurId")
    List<Commande> findCommandesByProduitProducteurId(@Param("producteurId") Integer producteurId);
}