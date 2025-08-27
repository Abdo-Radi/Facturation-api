package com.facturation.facturation_api.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

import com.facturation.facturation_api.dto.ClientDTO;
import com.facturation.facturation_api.dto.FactureDTO;
import com.facturation.facturation_api.dto.FactureExportDTO;
import com.facturation.facturation_api.dto.LigneFactureDTO;
import com.facturation.facturation_api.model.Client;
import com.facturation.facturation_api.model.Facture;
import com.facturation.facturation_api.model.LigneFacture;
import com.facturation.facturation_api.repository.ClientRepository;
import com.facturation.facturation_api.repository.FactureRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service  // Indique que cette classe est un service métier Spring
public class FactureService {

    private final FactureRepository factureRepository;
    private final ClientRepository clientRepository;

    // Injection des repositories via constructeur
    public FactureService(FactureRepository factureRepository, ClientRepository clientRepository) {
        this.factureRepository = factureRepository;
        this.clientRepository = clientRepository;
    }

    // Recherche une facture par son id
    public Optional<Facture> findById(Long id) {
        return factureRepository.findById(id);
    }

    // Création d'une facture avec calcul des totaux, transactionnelle
    @Transactional
    public Optional<Facture> createFacture(FactureDTO dto) {
        // Vérifie que le client existe bien
        Optional<Client> clientOpt = clientRepository.findById(dto.getClientId());
        if (clientOpt.isEmpty()) {
            return Optional.empty();
        }

        // Création d'une nouvelle instance Facture
        Facture facture = new Facture();
        facture.setClient(clientOpt.get());
        facture.setDate(dto.getDate());

        List<LigneFacture> lignes = new ArrayList<>();
        double totalHt = 0.0;
        double totalTva = 0.0;

        // Parcourt les lignes du DTO, crée les entités et calcule les montants
        for (LigneFactureDTO ligneDTO : dto.getLignes()) {
            LigneFacture ligne = new LigneFacture();
            ligne.setDescription(ligneDTO.getDescription());
            ligne.setQuantite(ligneDTO.getQuantite());
            ligne.setPrixUnitaireHt(ligneDTO.getPrixUnitaireHt());
            ligne.setTva(ligneDTO.getTva());
            ligne.setFacture(facture);

            lignes.add(ligne);

            double ligneHt = ligne.getQuantite() * ligne.getPrixUnitaireHt();
            totalHt += ligneHt;
            totalTva += ligneHt * ligne.getTva() / 100.0;
        }

        // Affecte les lignes et totaux à la facture
        facture.setLignes(lignes);
        facture.setTotalHt(totalHt);
        facture.setTotalTva(totalTva);
        facture.setTotalTtc(totalHt + totalTva);

        // Sauvegarde en base et retourne la nouvelle facture
        Facture saved = factureRepository.save(facture);
        return Optional.of(saved);
    }

    // Mapping d'une facture vers un DTO pour export JSON
    public FactureExportDTO mapToExportDTO(Facture facture) {
        FactureExportDTO exportDTO = new FactureExportDTO();
        exportDTO.setId(facture.getId());
        exportDTO.setDate(facture.getDate());

        ClientDTO clientDTO = new ClientDTO();
        clientDTO.setNom(facture.getClient().getNom());
        clientDTO.setEmail(facture.getClient().getEmail());
        clientDTO.setSiret(facture.getClient().getSiret());
        clientDTO.setDateCreation(facture.getClient().getDateCreation());
        exportDTO.setClient(clientDTO);

        List<LigneFactureDTO> lignesDTO = facture.getLignes().stream().map(ligne -> {
            LigneFactureDTO dto = new LigneFactureDTO();
            dto.setDescription(ligne.getDescription());
            dto.setQuantite(ligne.getQuantite());
            dto.setPrixUnitaireHt(ligne.getPrixUnitaireHt());
            dto.setTva(ligne.getTva());
            return dto;
        }).collect(Collectors.toList());
        exportDTO.setLignes(lignesDTO);

        exportDTO.setTotalHt(facture.getTotalHt());
        exportDTO.setTotalTva(facture.getTotalTva());
        exportDTO.setTotalTtc(facture.getTotalTtc());

        return exportDTO;
    }

    // Récupère la liste complète des factures
    public List<Facture> findAllFactures() {
        return factureRepository.findAll();
    }
}
