package com.facturation.facturation_api.repository;

import com.facturation.facturation_api.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository  // Déclare ce composant comme repository Spring
public interface ClientRepository extends JpaRepository<Client, Long> {
    // JpaRepository fournit les méthodes CRUD de base pour l'entité Client avec ID Long
    
}
