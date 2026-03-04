package com.agrisenegal.agrisenegal_api.auth.Repository;

import com.agrisenegal.agrisenegal_api.auth.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    /**
     * Récupère la liste des produits liés à un ID de catégorie spécifique.
     * Spring Data JPA infère la requête SQL à partir du nom de la méthode.
     * Le champ 'categorie' fait référence à la propriété Categorie dans l'entité Produit.
     * Le champ 'id' fait référence à l'ID de cette entité Categorie.
     */
    List<Produit> findByCategorieId(Long categorieId);

    // Note : Si l'ID de votre Catégorie est un Integer, utilisez int categorieId
    // List<Produit> findByCategorieId(Integer categorieId);
}