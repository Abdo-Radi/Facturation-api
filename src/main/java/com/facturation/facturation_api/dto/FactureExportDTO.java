package com.facturation.facturation_api.dto;

import java.time.LocalDate;
import java.util.List;

public class FactureExportDTO {

    private Long id;
    private LocalDate date;
    private ClientDTO client;
    private List<LigneFactureDTO> lignes;
    private double totalHt;
    private double totalTva;
    private double totalTtc;

    // Getters et setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public ClientDTO getClient() {
        return client;
    }

    public void setClient(ClientDTO client) {
        this.client = client;
    }

    public List<LigneFactureDTO> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneFactureDTO> lignes) {
        this.lignes = lignes;
    }

    public double getTotalHt() {
        return totalHt;
    }

    public void setTotalHt(double totalHt) {
        this.totalHt = totalHt;
    }

    public double getTotalTva() {
        return totalTva;
    }

    public void setTotalTva(double totalTva) {
        this.totalTva = totalTva;
    }

    public double getTotalTtc() {
        return totalTtc;
    }

    public void setTotalTtc(double totalTtc) {
        this.totalTtc = totalTtc;
    }
}
