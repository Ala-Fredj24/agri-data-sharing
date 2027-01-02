package tn.itbs.agri.donnees.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tn.itbs.agri.donnees.entity.CategorieDonnees;
import tn.itbs.agri.donnees.entity.Visibilite;

import java.util.List;

public record JeuDonneesRequest(
        @NotNull(message = "Le producteur est obligatoire") Long producteurId,
        @NotBlank(message = "Le titre est obligatoire") String titre,
        String description,
        @NotBlank(message = "Le format est obligatoire") String format,
        @NotNull(message = "La categorie est obligatoire") CategorieDonnees categorie,
        @NotNull(message = "La visibilite demandee est obligatoire") Visibilite visibiliteDemandee,
        List<@Valid MetadonneeDto> metadonnees
) {}
