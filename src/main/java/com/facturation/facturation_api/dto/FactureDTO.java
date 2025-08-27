package com.facturation.facturation_api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

public class FactureDTO {

    @NotNull
    private Long clientId;

    @NotNull
    private LocalDate date;

    @NotEmpty(message = "Une facture doit avoir au moins une ligne.")
    @Valid
    private List<LigneFactureDTO> lignes;

    // Getters et setters

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public List<LigneFactureDTO> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneFactureDTO> lignes) {
        this.lignes = lignes;
    }
}
