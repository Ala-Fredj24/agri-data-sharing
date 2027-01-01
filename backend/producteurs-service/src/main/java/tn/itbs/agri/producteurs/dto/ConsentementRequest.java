package tn.itbs.agri.producteurs.dto;

import jakarta.validation.constraints.NotNull;
import tn.itbs.agri.producteurs.entity.Consentement;

public record ConsentementRequest(@NotNull Consentement consentement) {}
