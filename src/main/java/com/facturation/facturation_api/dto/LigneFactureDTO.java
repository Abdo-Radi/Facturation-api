package com.facturation.facturation_api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LigneFactureDTO {

    @NotBlank
    private String description;

    @Min(1)
    private int quantite;

    @Min(0)
    private double prixUnitaireHt;

    @NotNull
    private Double tva;

    // Getters et setters

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double getPrixUnitaireHt() {
        return prixUnitaireHt;
    }

    public void setPrixUnitaireHt(double prixUnitaireHt) {
        this.prixUnitaireHt = prixUnitaireHt;
    }

    public Double getTva() {
        return tva;
    }

    public void setTva(Double tva) {
        this.tva = tva;
    }

    
}
