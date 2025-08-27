package com.facturation.facturation_api.repository;

import com.facturation.facturation_api.model.Facture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository  // Spécifie que cette interface est un repository Spring
public interface FactureRepository extends JpaRepository<Facture, Long> {
    // JpaRepository fournit automatiquement les opérations CRUD pour Facture
}
