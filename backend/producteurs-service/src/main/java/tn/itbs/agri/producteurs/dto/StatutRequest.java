package tn.itbs.agri.producteurs.dto;

import jakarta.validation.constraints.NotNull;
import tn.itbs.agri.producteurs.entity.StatutProducteur;

public record StatutRequest(@NotNull StatutProducteur statut) {}
