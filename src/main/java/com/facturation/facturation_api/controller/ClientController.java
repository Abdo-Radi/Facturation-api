package com.facturation.facturation_api.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.facturation.facturation_api.dto.ClientDTO;
import com.facturation.facturation_api.repository.ClientRepository;
import com.facturation.facturation_api.model.Client;

import java.util.List;

@RestController  // Indique que cette classe est un contrôleur REST, les méthodes retourneront des données JSON
@RequestMapping("/clients")  // Définit la base de l'URL pour toutes les méthodes (ex: /clients)
public class ClientController {

    // Injection du repository Client pour accéder aux données
    private final ClientRepository clientRepository;

    // Constructeur avec injection du repository (injection par constructeur recommandée)
    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    // Méthode HTTP GET pour récupérer la liste de tous les clients
    @GetMapping
    public List<Client> getAllClients() {
        // Recuperation de tous les clients via JpaRepository
        return clientRepository.findAll();
    }

    // Méthode HTTP GET pour récupérer un client précis via son id passé dans l'URL
    @GetMapping("/{id}")
    public ResponseEntity<Client> getClient(@PathVariable Long id) {
        // Recherche du client : retourne 200 + client si trouvé, sinon 404 Not Found
        return clientRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Méthode HTTP POST pour créer un nouveau client
    @PostMapping
    public ResponseEntity<Client> createClient(@RequestBody @Valid ClientDTO clientDTO) {
        // Création d'un objet Client à partir des données reçues (DTO)
        Client client = new Client();
        client.setNom(clientDTO.getNom());
        client.setEmail(clientDTO.getEmail());
        client.setSiret(clientDTO.getSiret());
        client.setDateCreation(clientDTO.getDateCreation());

        // Sauvegarde en base de données
        Client savedClient = clientRepository.save(client);

        // Retourne la réponse HTTP 201 Created avec le client créé dans le corps de la réponse
        return new ResponseEntity<>(savedClient, HttpStatus.CREATED);
    }
}
