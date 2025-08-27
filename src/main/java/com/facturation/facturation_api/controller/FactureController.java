package com.facturation.facturation_api.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.facturation.facturation_api.dto.FactureDTO;
import com.facturation.facturation_api.dto.FactureExportDTO;
import com.facturation.facturation_api.model.Facture;
import com.facturation.facturation_api.service.FactureService;

import java.util.List;

@RestController  // Annoté comme contrôleur REST, produira des réponses JSON
@RequestMapping("/factures")  // Base URL pour toutes les opérations factures
public class FactureController {

    // Injection du service métier pour la gestion des factures
    private final FactureService factureService;

    // Injection via constructeur (injection recommandée)
    public FactureController(FactureService factureService) {
        this.factureService = factureService;
    }

    /**
     * Récupère la liste complète des factures sous forme de DTO d'export
     * GET /factures
     * 
     * @return Liste des factures exportables (DTO) en JSON
     */
    @GetMapping
    public List<FactureExportDTO> getAllFactures() {
        // Récupère les entités Facture depuis le service
        List<Facture> factures = factureService.findAllFactures();
        
        // Mappe chaque entité vers un DTO d’export pour éviter les problèmes de sérialisation directe
        return factures.stream()
                       .map(factureService::mapToExportDTO)
                       .toList();
    }

    /**
     * Créé une nouvelle facture
     * POST /factures
     * 
     * @param dto Représente les données d’entrée de la facture (DTO de création)
     * @return ResponseEntity avec la facture créée ou BAD_REQUEST si échec
     */
    @PostMapping
    public ResponseEntity<Facture> createFacture(@RequestBody @Valid FactureDTO dto) {
        // Appelle le service pour créer la facture, retourne CREATED si succès, BAD_REQUEST sinon
        return factureService.createFacture(dto)
                .map(facture -> new ResponseEntity<>(facture, HttpStatus.CREATED))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.BAD_REQUEST));
    }

    /**
     * Exporte une facture spécifique en JSON structuré (DTO export)
     * GET /factures/{id}/export
     * 
     * @param id Identifiant de la facture à exporter
     * @return ResponseEntity comportant le DTO export ou 404 si facture non trouvée
     */
    @GetMapping("/{id}/export")
    public ResponseEntity<FactureExportDTO> exportFacture(@PathVariable Long id) {
        // Recherche la facture par son id et mappe en DTO export
        return factureService.findById(id)
            .map(facture -> ResponseEntity.ok(factureService.mapToExportDTO(facture)))
            .orElse(ResponseEntity.notFound().build());
    }
}
