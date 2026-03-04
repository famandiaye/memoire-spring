package com.agrisenegal.agrisenegal_api.auth.Repository;


import com.agrisenegal.agrisenegal_api.auth.model.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Long> {
    // Méthodes CRUD standard héritées de JpaRepository
}