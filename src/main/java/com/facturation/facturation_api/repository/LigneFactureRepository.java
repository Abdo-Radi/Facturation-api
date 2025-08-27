package com.facturation.facturation_api.repository;

import com.facturation.facturation_api.model.LigneFacture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository  // Indique à Spring qu'il s'agit d'un composant de type repository
public interface LigneFactureRepository extends JpaRepository<LigneFacture, Long> {
    // Fournit les méthodes CRUD de base pour l'entité LigneFacture
    // Pas besoin d'implémentation, Spring Data gère cela automatiquement
}
